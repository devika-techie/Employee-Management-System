package com.kodnest.employeemanagement;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Add extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;
	private JTextField name;
	private JTextField gender;
	private JTextField salary;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Add frame = new Add();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Add() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 0, 255));
		contentPane.setBackground(new Color(0, 128, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Enter id :");
		lblNewLabel_1.setBounds(35, 69, 87, 12);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Enter Name :");
		lblNewLabel_1_1.setBounds(35, 106, 87, 12);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Enter Gender :");
		lblNewLabel_1_2.setBounds(35, 149, 87, 12);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Enter salary :");
		lblNewLabel_1_3.setBounds(35, 185, 87, 12);
		contentPane.add(lblNewLabel_1_3);
		
		id = new JTextField();
		id.setBounds(169, 66, 96, 18);
		contentPane.add(id);
		id.setColumns(10);
		
		name = new JTextField();
		name.setColumns(10);
		name.setBounds(169, 103, 96, 18);
		contentPane.add(name);
		
		gender = new JTextField();
		gender.setColumns(10);
		gender.setBounds(169, 146, 96, 18);
		contentPane.add(gender);
		
		salary = new JTextField();
		salary.setColumns(10);
		salary.setBounds(169, 182, 96, 18);
		contentPane.add(salary);
		
		JButton Add = new JButton("Add Employee");
		Add.setForeground(new Color(0, 0, 0));
		Add.setBackground(new Color(165, 42, 42));
		Add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int empId = Integer.parseInt(id.getText());
					String empName = name.getText();
					String empGender = gender.getText();
					int empSalary = Integer.parseInt(salary.getText());
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kodnest?user=root&password=root");
					PreparedStatement ps = con.prepareStatement("insert into employee (id, name, gender, salary) values(?,?,?,?)");
					ps.setInt(1, empId);
					ps.setString(2, empName);
					ps.setString(3, empGender);
					ps.setInt(4, empSalary);

	                int rows = ps.executeUpdate();
					
					
					 if (rows > 0) {
	                        JOptionPane.showMessageDialog(null, "Employee added successfully!");
	                        id.setText(""); name.setText(""); gender.setText(""); salary.setText("");
	                    } else {
	                        JOptionPane.showMessageDialog(null, "Failed to add employee!");
	                    }    
					
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		Add.setBounds(93, 217, 103, 36);
		contentPane.add(Add);
		
		JButton btnNewButton = new JButton("Back");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Index index = new Index();
				index.setVisible(true);
				 dispose();
			}
		});
		btnNewButton.setBounds(274, 225, 66, 20);
		contentPane.add(btnNewButton);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(240, 248, 255));
		panel.setBounds(0, 0, 381, 42);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Add Employeee");
		lblNewLabel.setBounds(120, 5, 132, 35);
		panel.add(lblNewLabel);
		lblNewLabel.setBackground(new Color(0, 128, 0));
		lblNewLabel.setForeground(new Color(0, 0, 0));

	}
}
