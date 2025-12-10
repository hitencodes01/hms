
import javax.swing.*;

import bg.BGPanel;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    JPanel panel;
    JTextField username;
    JPasswordField password;
    JButton login, cancel;

    Login() {
        panel = new BGPanel();
        panel.setLayout(null);

        JLabel user = new JLabel("Username");
        user.setBounds(40, 20, 100, 30);
        panel.add(user);

        username = new JTextField();
        username.setBounds(150, 20, 150, 30);
        panel.add(username);

        JLabel pass = new JLabel("Password");
        pass.setBounds(40, 70, 100, 30);
        panel.add(pass);

        password = new JPasswordField();
        password.setBounds(150, 70, 150, 30);
        panel.add(password);

        login = new JButton("Login");
        login.setBounds(40, 150, 120, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        panel.add(login);

        cancel = new JButton("Cancel");
        cancel.setBounds(180, 150, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        panel.add(cancel);

        add(panel);
        setSize(1650,1080);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            String user = username.getText();
            String pass = new String(password.getPassword());
            try {
                Conn con = new Conn();
                // Simple Login Logic
                String query = "select * from login where username=? and password=?";
                PreparedStatement post = con.prepareStatement(query);
                post.setString(1, user);
                post.setString(2, pass);
                ResultSet rs = post.executeQuery();

                if (rs.next()) {
                    String role = rs.getString("role"); // Assuming role column exists from my schema
                    setVisible(false);
                    if ("admin".equalsIgnoreCase(role)) {
                        new AdminDashboard();
                    } else {
                        new ReceptionistDashboard();
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
