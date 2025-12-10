
import javax.swing.*;

import bg.BGPanel;

import java.awt.*;
import java.sql.*;
import java.util.Date;
import java.awt.event.*;

public class AddCustomer extends JFrame implements ActionListener {

    JComboBox<String> comboid;
    JTextField number, name, country, deposit;
    JRadioButton male, female;
    Choice croom;
    JLabel checkintime;
    JButton add, back;

    AddCustomer() {
        setContentPane(new BGPanel());
        setLayout(null);

        JLabel text = new JLabel("NEW CUSTOMER FORM");
        text.setBounds(100, 20, 300, 30);
        text.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(text);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(35, 80, 100, 20);
        lblId.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(lblId);

        String options[] = { "Aadhar Card", "Passport", "Driving License", "Voter-id Card", "Ration Card" };
        comboid = new JComboBox<>(options);
        comboid.setBounds(200, 80, 150, 25);
        comboid.setBackground(Color.WHITE);
        add(comboid);

        JLabel lblNumber = new JLabel("Number");
        lblNumber.setBounds(35, 120, 100, 20);
        lblNumber.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(lblNumber);

        number = new JTextField();
        number.setBounds(200, 120, 150, 25);
        add(number);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(35, 160, 100, 20);
        lblName.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(lblName);

        name = new JTextField();
        name.setBounds(200, 160, 150, 25);
        add(name);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(35, 200, 100, 20);
        lblGender.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(lblGender);

        male = new JRadioButton("Male");
        male.setBounds(200, 200, 60, 25);
        male.setFont(new Font("Raleway", Font.PLAIN, 14));
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(270, 200, 100, 25);
        female.setFont(new Font("Raleway", Font.PLAIN, 14));
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        JLabel lblCountry = new JLabel("Country");
        lblCountry.setBounds(35, 240, 100, 20);
        lblCountry.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(lblCountry);

        country = new JTextField();
        country.setBounds(200, 240, 150, 25);
        add(country);

        JLabel lblRoom = new JLabel("Room Number");
        lblRoom.setBounds(35, 280, 150, 20);
        lblRoom.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(lblRoom);

        croom = new Choice();
        try {
            Conn c = new Conn();
            String query = "select * from room where availability = 'Available'";
            ResultSet rs = c.s.executeQuery(query);
            while (rs.next()) {
                croom.add(rs.getString("roomnumber"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        croom.setBounds(200, 280, 150, 25);
        add(croom);

        JLabel lblTime = new JLabel("Checkin Time");
        lblTime.setBounds(35, 320, 150, 20);
        lblTime.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(lblTime);

        Date date = new Date();

        checkintime = new JLabel("" + date);
        checkintime.setBounds(200, 320, 150, 25);
        checkintime.setFont(new Font("Raleway", Font.PLAIN, 16));
        add(checkintime);

        JLabel lblDeposit = new JLabel("Deposit");
        lblDeposit.setBounds(35, 360, 100, 20);
        lblDeposit.setFont(new Font("Raleway", Font.PLAIN, 20));
        add(lblDeposit);

        deposit = new JTextField();
        deposit.setBounds(200, 360, 150, 25);
        add(deposit);

        add = new JButton("Add");
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.setBounds(50, 410, 120, 30);
        add.addActionListener(this);
        add(add);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(200, 410, 120, 30);
        back.addActionListener(this);
        add(back);

        setBounds(350, 200, 800, 550);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String id = (String) comboid.getSelectedItem();
            String number_ = number.getText();
            String name_ = name.getText();
            String gender = null;
            if (male.isSelected()) {
                gender = "Male";
            } else {
                gender = "Female";
            }
            String country_ = country.getText();
            String room = croom.getSelectedItem();
            String time = checkintime.getText();
            String deposit_ = deposit.getText();

            try {
                String query = "insert into customer values('" + id + "', '" + number_ + "', '" + name_ + "', '"
                        + gender + "', '" + country_ + "', '" + room + "', '" + time + "', '" + deposit_ + "')";
                String query2 = "update room set availability = 'Occupied' where roomnumber = '" + room + "'";

                Conn c = new Conn();
                c.s.executeUpdate(query);
                c.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "New Customer Added Successfully");

                setVisible(false);
                new ReceptionistDashboard();

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new ReceptionistDashboard();
        }
    }

    public static void main(String[] args) {
        new AddCustomer();
    }
}
