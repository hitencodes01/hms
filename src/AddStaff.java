
import javax.swing.*;

import bg.BGPanel;

import java.awt.*;
import java.awt.event.*;

public class AddStaff extends JFrame implements ActionListener {

    JTextField name, age, salary, phone, email, aadhar;
    JRadioButton male, female;
    JComboBox<String> job;
    JButton submit;

    AddStaff() {
        setContentPane(new BGPanel());
        setLayout(null);

        JLabel heading = new JLabel("ADD STAFF DETAILS");
        heading.setFont(new Font("Tahoma", Font.BOLD, 18));
        heading.setBounds(150, 20, 200, 20);
        add(heading);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(60, 80, 120, 30);
        lblName.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblName);

        name = new JTextField();
        name.setBounds(200, 80, 150, 30);
        add(name);

        JLabel lblAge = new JLabel("Age");
        lblAge.setBounds(60, 130, 120, 30);
        lblAge.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblAge);

        age = new JTextField();
        age.setBounds(200, 130, 150, 30);
        add(age);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(60, 180, 120, 30);
        lblGender.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblGender);

        male = new JRadioButton("Male");
        male.setBounds(200, 180, 70, 30);
        male.setFont(new Font("Tahoma", Font.PLAIN, 14));
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(280, 180, 70, 30);
        female.setFont(new Font("Tahoma", Font.PLAIN, 14));
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        JLabel lblJob = new JLabel("Job");
        lblJob.setBounds(60, 230, 120, 30);
        lblJob.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblJob);

        String str[] = { "Front Desk Clerks", "Porters", "Housekeeping", "Kitchen Staff", "Room Service", "Chefs",
                "Waiter/Waitress", "Manager", "Accountant" };
        job = new JComboBox<>(str);
        job.setBounds(200, 230, 150, 30);
        job.setBackground(Color.WHITE);
        add(job);

        JLabel lblSalary = new JLabel("Salary");
        lblSalary.setBounds(60, 280, 120, 30);
        lblSalary.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblSalary);

        salary = new JTextField();
        salary.setBounds(200, 280, 150, 30);
        add(salary);

        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(60, 330, 120, 30);
        lblPhone.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblPhone);

        phone = new JTextField();
        phone.setBounds(200, 330, 150, 30);
        add(phone);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(60, 380, 120, 30);
        lblEmail.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblEmail);

        email = new JTextField();
        email.setBounds(200, 380, 150, 30);
        add(email);

        JLabel lblAadhar = new JLabel("Aadhar");
        lblAadhar.setBounds(60, 430, 120, 30);
        lblAadhar.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblAadhar);

        aadhar = new JTextField();
        aadhar.setBounds(200, 430, 150, 30);
        add(aadhar);

        submit = new JButton("SUBMIT");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setBounds(200, 480, 150, 30);
        submit.addActionListener(this);
        add(submit);

        setBounds(350, 200, 850, 570);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String name_ = name.getText();
        String age_ = age.getText();
        String salary_ = salary.getText();
        String phone_ = phone.getText();
        String email_ = email.getText();
        String aadhar_ = aadhar.getText();

        String gender = null;
        if (male.isSelected()) {
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        }

        String job_ = (String) job.getSelectedItem();

        try {
            Conn c = new Conn();
            String query = "insert into employee values('" + name_ + "', '" + age_ + "', '" + gender + "', '" + job_
                    + "', '" + salary_ + "', '" + phone_ + "', '" + email_ + "', '" + aadhar_ + "')";

            c.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Employee Added Successfully");
            setVisible(false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new AddStaff();
    }
}
