package com.kodnest.employeemanagement;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.sql.DriverManager;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Fetch extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Fetch frame = new Fetch();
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
	public Fetch() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 255, 240));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 250, 154));
		panel.setBounds(0, 0, 362, 25);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("FETCH EMPLOYEE");
		lblNewLabel.setBackground(new Color(0, 250, 154));
		lblNewLabel.setBounds(127, 0, 132, 20);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Id :");
		lblNewLabel_1.setBounds(28, 87, 68, 25);
		contentPane.add(lblNewLabel_1);
		
		id = new JTextField();
		id.setBounds(130, 90, 111, 18);
		contentPane.add(id);
		id.setColumns(10);
		
		JTextArea result = new JTextArea();
		result.setBackground(new Color(0, 250, 154));
		result.setBounds(10, 178, 355, 85);
		contentPane.add(result);
		
		JButton back = new JButton("back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Index index = new Index();
				index.setVisible(true);
				dispose();
			}
		});
		back.setBounds(213, 137, 76, 20);
		contentPane.add(back);
		
		JButton fetch = new JButton("Fetch");
		fetch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int empId = Integer.parseInt(id.getText());
					
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kodnest","root","root");
					PreparedStatement ps = con.prepareStatement("select * from employee where id = ?");
					ps.setInt(1, empId);
					java.sql.ResultSet rs = ps.executeQuery();
					if (rs.next()) {
						result.setText("ID : " + rs.getInt(1) + "\n" +  "Name : " + rs.getString(2) + "\n" + "Gender : " + rs.getString(3) + "\n" + "Salary: " + rs.getInt(4));
							
					} else  {
						result.setText("Employee is not found");
					}
					con.close();
					
				} catch(Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		fetch.setBounds(97, 137, 84, 20);
		contentPane.add(fetch);

	}
}
