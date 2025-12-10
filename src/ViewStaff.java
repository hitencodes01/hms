
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

import bg.BGPanel;

import java.util.Vector;

public class ViewStaff extends JFrame implements ActionListener {

    JTable table;
    JButton back;

    ViewStaff() {
        setLayout(null);
        setContentPane(new BGPanel());

        table = new JTable();

        // Wrap table in ScrollPane for headers to show
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 40, 1000, 400);
        add(sp);

        try {
            Conn c = new Conn();
            String query = "select * from employee";
            ResultSet rs = c.s.executeQuery(query);

            table.setModel(buildTableModel(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(420, 500, 120, 30);
        back.addActionListener(this);
        add(back);

        // Labels are redundant if I use ScrollPane with headers, but sticking to
        // original design style mostly.
        // Actually, with ScrollPane and buildTableModel, headers come from DB.
        // The original hardcoded labels might overlap or look weird if I don't remove
        // them or adjust.
        // I will remove the manual labels since Table headers are better.

        setBounds(300, 200, 1000, 600);
        setVisible(true);
    }

    public static DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();

        // names of columns
        Vector<String> columnNames = new Vector<String>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columnNames.add(metaData.getColumnName(column));
        }

        // data of the table
        Vector<Vector<Object>> data = new Vector<Vector<Object>>();
        while (rs.next()) {
            Vector<Object> vector = new Vector<Object>();
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                vector.add(rs.getObject(columnIndex));
            }
            data.add(vector);
        }

        return new DefaultTableModel(data, columnNames);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new ViewStaff();
    }
}
