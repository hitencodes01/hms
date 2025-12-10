
import javax.swing.*;

import bg.BGPanel;

import java.awt.*;
import java.sql.*;
import java.util.Date;
import java.awt.event.*;

public class CheckOut extends JFrame implements ActionListener {

    Choice ccustomer;
    JLabel roomNumber, checkinTime, checkinTimeVal, checkoutTime, checkoutTimeVal;
    JButton checkout, back;

    CheckOut() {
        setContentPane(new BGPanel());
        setLayout(null);

        JLabel text = new JLabel("Checkout");
        text.setBounds(100, 20, 100, 30);
        text.setForeground(Color.BLUE);
        text.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(text);

        JLabel lblId = new JLabel("Customer Id");
        lblId.setBounds(30, 80, 100, 30);
        add(lblId);

        ccustomer = new Choice();
        ccustomer.setBounds(150, 80, 150, 25);
        add(ccustomer);

        // Load initial customer
        // We need to load customers
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from customer");
            while (rs.next()) {
                ccustomer.add(rs.getString("number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblRoom = new JLabel("Room Number");
        lblRoom.setBounds(30, 130, 100, 30);
        add(lblRoom);

        roomNumber = new JLabel();
        roomNumber.setBounds(150, 130, 100, 30);
        add(roomNumber);

        JLabel lblCheckin = new JLabel("Checkin Time");
        lblCheckin.setBounds(30, 180, 100, 30);
        add(lblCheckin);

        checkinTimeVal = new JLabel();
        checkinTimeVal.setBounds(150, 180, 250, 30); // wider for long date strings
        add(checkinTimeVal);

        JLabel lblCheckout = new JLabel("Checkout Time");
        lblCheckout.setBounds(30, 230, 100, 30);
        add(lblCheckout);

        Date date = new Date();
        checkoutTimeVal = new JLabel("" + date);
        checkoutTimeVal.setBounds(150, 230, 250, 30);
        add(checkoutTimeVal);

        checkout = new JButton("Checkout");
        checkout.setBackground(Color.BLACK);
        checkout.setForeground(Color.WHITE);
        checkout.setBounds(30, 280, 120, 30);
        checkout.addActionListener(this);
        add(checkout);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(170, 280, 120, 30);
        back.addActionListener(this);
        add(back);

        // Auto-populate first customer details if available
        // Need ItemListener for Choice switch
        ccustomer.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                loadCustomerDetails(ccustomer.getSelectedItem());
            }
        });

        // Initial Load
        if (ccustomer.getItemCount() > 0) {
            loadCustomerDetails(ccustomer.getSelectedItem());
        }

        setBounds(300, 200, 800, 400);
        setVisible(true);
    }

    private void loadCustomerDetails(String id) {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from customer where number = '" + id + "'");
            while (rs.next()) {
                roomNumber.setText(rs.getString("room_number"));
                checkinTimeVal.setText(rs.getString("checkintime"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == checkout) {
            String query1 = "delete from customer where number = '" + ccustomer.getSelectedItem() + "'";
            String query2 = "update room set availability = 'Available' where roomnumber = '" + roomNumber.getText()
                    + "'";

            try {
                Conn c = new Conn();
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "Checkout Done");
                setVisible(false);
                new ReceptionistDashboard();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new ReceptionistDashboard();
        }
    }

    public static void main(String[] args) {
        new CheckOut();
    }
}
