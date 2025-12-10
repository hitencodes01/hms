
import javax.swing.*;

import bg.BGPanel;

import java.awt.*;
import java.awt.event.*;

public class ManageRooms extends JFrame implements ActionListener {

    JTextField roomNumber, price;
    JComboBox<String> available, clean, type;
    JButton add, cancel;

    ManageRooms() {
        setContentPane(new BGPanel());
        setLayout(null);

        JLabel heading = new JLabel("Add Rooms");
        heading.setFont(new Font("Tahoma", Font.BOLD, 18));
        heading.setBounds(150, 20, 200, 20);
        add(heading);

        JLabel lblRoomno = new JLabel("Room Number");
        lblRoomno.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblRoomno.setBounds(60, 80, 120, 30);
        add(lblRoomno);

        roomNumber = new JTextField();
        roomNumber.setBounds(200, 80, 150, 30);
        add(roomNumber);

        JLabel lblAvailable = new JLabel("Available");
        lblAvailable.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblAvailable.setBounds(60, 130, 120, 30);
        add(lblAvailable);

        String availableOptions[] = { "Available", "Occupied" };
        available = new JComboBox<>(availableOptions);
        available.setBounds(200, 130, 150, 30);
        available.setBackground(Color.WHITE);
        add(available);

        JLabel lblClean = new JLabel("Cleaning Status");
        lblClean.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblClean.setBounds(60, 180, 120, 30);
        add(lblClean);

        String cleanOptions[] = { "Cleaned", "Dirty" };
        clean = new JComboBox<>(cleanOptions);
        clean.setBounds(200, 180, 150, 30);
        clean.setBackground(Color.WHITE);
        add(clean);

        JLabel lblPrice = new JLabel("Price");
        lblPrice.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblPrice.setBounds(60, 230, 120, 30);
        add(lblPrice);

        price = new JTextField();
        price.setBounds(200, 230, 150, 30);
        add(price);

        JLabel lblType = new JLabel("Bed Type");
        lblType.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblType.setBounds(60, 280, 120, 30);
        add(lblType);

        String typeOptions[] = { "Single Bed", "Double Bed" };
        type = new JComboBox<>(typeOptions);
        type.setBounds(200, 280, 150, 30);
        type.setBackground(Color.WHITE);
        add(type);

        add = new JButton("Add Room");
        add.setForeground(Color.WHITE);
        add.setBackground(Color.BLACK);
        add.setBounds(60, 350, 130, 30);
        add.addActionListener(this);
        add(add);

        cancel = new JButton("Cancel");
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.setBounds(220, 350, 130, 30);
        cancel.addActionListener(this);
        add(cancel);

        setBounds(330, 200, 940, 470);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String roomNumber_ = roomNumber.getText();
            String availability_ = (String) available.getSelectedItem();
            String status_ = (String) clean.getSelectedItem();
            String price_ = price.getText();
            String type_ = (String) type.getSelectedItem();

            try {
                Conn c = new Conn();
                String query = "insert into room values('" + roomNumber_ + "', '" + availability_ + "', '" + status_
                        + "', '" + price_ + "', '" + type_ + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "New Room Added Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new ManageRooms();
    }
}
