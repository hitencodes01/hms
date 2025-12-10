
import javax.swing.*;

import bg.BGPanel;

import java.awt.*;
import java.awt.event.*;

public class ReceptionistDashboard extends JFrame implements ActionListener {

    JButton newCustomer, rooms, department, allEmployee, managerInfo, checkout, updateStatus, roomStatus, pickup,
            searchRoom, logout;

    ReceptionistDashboard() {
        setContentPane(new BGPanel());
        setLayout(null);

        JLabel heading = new JLabel("Welcome Receptionist");
        heading.setBounds(100, 100, 400, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 25));
        add(heading);

        newCustomer = new JButton("New Customer Form");
        newCustomer.setBounds(10, 30, 200, 30);
        newCustomer.setBackground(Color.BLACK);
        newCustomer.setForeground(Color.WHITE);
        newCustomer.addActionListener(this);
        add(newCustomer);

        rooms = new JButton("Room");
        rooms.setBounds(10, 70, 200, 30);
        rooms.setBackground(Color.BLACK);
        rooms.setForeground(Color.WHITE);
        rooms.addActionListener(this);
        add(rooms);

        allEmployee = new JButton("All Employee");
        allEmployee.setBounds(10, 150, 200, 30);
        allEmployee.setBackground(Color.BLACK);
        allEmployee.setForeground(Color.WHITE);
        // allEmployee.addActionListener(this);
        add(allEmployee);

        managerInfo = new JButton("Manager Info");
        managerInfo.setBounds(10, 190, 200, 30);
        managerInfo.setBackground(Color.BLACK);
        managerInfo.setForeground(Color.WHITE);
        // managerInfo.addActionListener(this);
        add(managerInfo);

        checkout = new JButton("Checkout");
        checkout.setBounds(10, 230, 200, 30);
        checkout.setBackground(Color.BLACK);
        checkout.setForeground(Color.WHITE);
        checkout.addActionListener(this);
        add(checkout);

        updateStatus = new JButton("Update Status");
        updateStatus.setBounds(10, 270, 200, 30);
        updateStatus.setBackground(Color.BLACK);
        updateStatus.setForeground(Color.WHITE);
        // updateStatus.addActionListener(this);
        add(updateStatus);

        roomStatus = new JButton("Update Room Status");
        roomStatus.setBounds(10, 310, 200, 30);
        roomStatus.setBackground(Color.BLACK);
        roomStatus.setForeground(Color.WHITE);
        // roomStatus.addActionListener(this);
        add(roomStatus);

        searchRoom = new JButton("Search Room");
        searchRoom.setBounds(10, 390, 200, 30);
        searchRoom.setBackground(Color.BLACK);
        searchRoom.setForeground(Color.WHITE);
        searchRoom.addActionListener(this);
        add(searchRoom);

        logout = new JButton("Logout");
        logout.setBounds(10, 430, 200, 30);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.addActionListener(this);
        add(logout);

        setBounds(350, 200, 800, 570);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == newCustomer) {
            setVisible(false);
            new AddCustomer();
        } else if (ae.getSource() == rooms) {
            setVisible(false);
            new Room();
        } else if (ae.getSource() == checkout) {
            setVisible(false);
            new CheckOut();
        } else if (ae.getSource() == searchRoom) {
            setVisible(false);
            new SearchRoom();
        } else if (ae.getSource() == logout) {
            setVisible(false);
            System.exit(0);
            new Login();
        }
    }

    public static void main(String[] args) {
        new ReceptionistDashboard();
    }
}
