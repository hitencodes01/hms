
import javax.swing.*;

import bg.BGPanel;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Room extends JFrame implements ActionListener {

    JTable table;
    JButton back;

    Room() {
        setLayout(null);
        setContentPane(new BGPanel());

        table = new JTable();

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 40, 500, 400); // adjusted width to match frame roughly or just 500
        add(sp);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from room");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(200, 500, 120, 30);
        back.addActionListener(this);
        add(back);

        setBounds(300, 200, 1050, 600);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new ReceptionistDashboard();
    }

    public static void main(String[] args) {
        new Room();
    }
}
