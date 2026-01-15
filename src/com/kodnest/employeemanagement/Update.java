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
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Update extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	
	String url = "jdbc:mysql://localhost:3306/kodnest"; // your DB name
    String user = "root";
    String password = "root";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Update frame = new Update();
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
	public Update() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(230, 230, 250));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 364, 28);
		panel.setBackground(new Color(0, 204, 153));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("        UPDATE EMPLOYEE                     ");
		lblNewLabel.setBounds(97, 0, 381, 28);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter ID");
		lblNewLabel_1.setBounds(10, 54, 88, 12);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Name :");
		lblNewLabel_1_1.setBounds(10, 97, 88, 12);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Gender :");
		lblNewLabel_1_1_1.setBounds(10, 138, 88, 12);
		contentPane.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Salary :");
		lblNewLabel_1_1_1_1.setBounds(10, 178, 88, 12);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		textField = new JTextField();
		textField.setBounds(108, 51, 96, 18);
		contentPane.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(108, 94, 96, 18);
		textField_1.setColumns(10);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setBounds(108, 135, 96, 18);
		textField_2.setColumns(10);
		contentPane.add(textField_2);
		
		textField_3 = new JTextField();
		textField_3.setBounds(108, 175, 96, 18);
		textField_3.setColumns(10);
		contentPane.add(textField_3);
		
		JButton id = new JButton("Fetch");
		id.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int empId = Integer.parseInt(textField.getText());
					Connection con = DriverManager.getConnection(url, user, password);
					PreparedStatement ps = con.prepareStatement("select * from employee where id = ?");
					ps.setInt(1, empId);
                    ResultSet rs = ps.executeQuery();
					
					if(rs.next()) {
	                    textField_1.setText(rs.getString("name"));
	                    textField_2.setText(rs.getString("gender"));
	                    textField_3.setText(String.valueOf(rs.getInt("salary")));
	                } else {
	                    JOptionPane.showMessageDialog(null, "Employee not found");
	                    textField_1.setText("");
	                    textField_2.setText("");
	                    textField_3.setText("");
	                }
	                con.close();
					
				} catch (Exception e1) {
					e1.printStackTrace();
				}
				
			}
		});
		id.setBounds(246, 50, 107, 20);
		contentPane.add(id);
		
		
		JButton name = new JButton("update name");
		name.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int empId = Integer.parseInt(textField.getText());
					String empName = textField_1.getText();
					Connection con = DriverManager.getConnection(url, user, password);
					PreparedStatement ps = con.prepareStatement("update employee set name = ? where id = ?");
					ps.setString(1, empName);
					ps.setInt(2, empId);
					int rowsUpdated = ps.executeUpdate(); // returns number of rows updated
			        if(rowsUpdated > 0) {
			            JOptionPane.showMessageDialog(null, "Name updated!");
			        } else {
			            JOptionPane.showMessageDialog(null, "Employee not found!");
			        }

			        ps.close();
			        con.close();
						
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		name.setBounds(246, 93, 107, 20);
		contentPane.add(name);
		
		JButton gender = new JButton("update gender");
		gender.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int empId = Integer.parseInt(textField.getText());
					String empGender = textField_2.getText();
					Connection con = DriverManager.getConnection(url, user, password);
					PreparedStatement ps = con.prepareStatement("update employee set gender = ? where id = ?");
					ps.setString(1, empGender);
	                ps.setInt(2, empId);
	                int rowsUpdated = ps.executeUpdate(); // returns number of rows updated
	                if(rowsUpdated > 0) {
	                    JOptionPane.showMessageDialog(null, "Gender updated!");
	                } else {
	                    JOptionPane.showMessageDialog(null, "Employee not found!");
	                }

	                ps.close();
	                con.close();
					
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		gender.setBounds(246, 134, 107, 20);
		contentPane.add(gender);
		
		JButton salary = new JButton("update salary");
		salary.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int empId = Integer.parseInt(textField.getText());
					int empSalary = Integer.parseInt(textField_3.getText());
					Connection con = DriverManager.getConnection(url, user, password);
					PreparedStatement ps = con.prepareStatement("update employee set salary = ? where id = ?");
					ps.setInt(1, empSalary);
					ps.setInt(2, empId);
					int rowsUpdated = ps.executeUpdate(); // returns number of rows updated
	                if(rowsUpdated > 0) {
	                    JOptionPane.showMessageDialog(null, "Salary updated!");
	                } else {
	                    JOptionPane.showMessageDialog(null, "Employee not found!");
	                }

	                ps.close();
	                con.close();
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		salary.setBounds(246, 174, 107, 20);
		contentPane.add(salary);
		
		JButton back = new JButton("back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Index index = new Index();
				index.setVisible(true);
				dispose();
			}
		});
		back.setBackground(new Color(51, 255, 204));
		back.setBounds(149, 220, 65, 20);
		contentPane.add(back);

	}
}
