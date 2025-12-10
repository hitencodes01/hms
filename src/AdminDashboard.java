
import javax.swing.*;

import bg.BGPanel;

import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener {

    AdminDashboard() {
        setContentPane(new BGPanel());
        setLayout(null);

        JLabel heading = new JLabel("Welcome Admin");
        heading.setBounds(100, 100, 400, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 25));
        add(heading);

        // Menu Bar
        JMenuBar mb = new JMenuBar();
        setJMenuBar(mb);

        JMenu m1 = new JMenu("HOTEL MANAGEMENT");
        mb.add(m1);

        JMenuItem reception = new JMenuItem("RECEPTION");
        reception.addActionListener(this);
        m1.add(reception);

        JMenu m2 = new JMenu("ADMIN");
        mb.add(m2);

        JMenuItem addEmployee = new JMenuItem("ADD EMPLOYEE");
        addEmployee.addActionListener(this);
        m2.add(addEmployee);

        JMenuItem viewEmployee = new JMenuItem("VIEW EMPLOYEE");
        viewEmployee.addActionListener(this);
        m2.add(viewEmployee);

        JMenuItem addRoom = new JMenuItem("ADD ROOMS");
        addRoom.addActionListener(this);
        m2.add(addRoom);

        JMenuItem addDrivers = new JMenuItem("ADD DRIVERS");
        addDrivers.addActionListener(this);
        m2.add(addDrivers);

        JMenuItem viewRooms = new JMenuItem("VIEW ROOMS");
        viewRooms.addActionListener(this);
        m2.add(viewRooms);

        setBounds(0, 0, 1950, 1000);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String msg = ae.getActionCommand();
        try {
            if (msg.equals("ADD EMPLOYEE")) {
                new AddStaff();
            } else if (msg.equals("VIEW EMPLOYEE")) {
                new ViewStaff();
            } else if (msg.equals("ADD ROOMS")) {
                new ManageRooms();
            } else if (msg.equals("ADD DRIVERS")) {
                // new AddDriver();
            } else if (msg.equals("VIEW ROOMS")) {
                new Room();
            } else if (msg.equals("RECEPTION")) {
                new ReceptionistDashboard();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new AdminDashboard();
    }
}
