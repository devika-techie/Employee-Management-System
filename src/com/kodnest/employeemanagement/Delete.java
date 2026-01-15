package com.kodnest.employeemanagement;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class Delete extends JFrame {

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
					Delete frame = new Delete();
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
	public Delete() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 255));
		panel.setBounds(0, 0, 363, 26);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("DELETE EMPLOYEE");
		lblNewLabel.setBounds(116, 0, 247, 26);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Id :");
		lblNewLabel_1.setBounds(40, 78, 88, 12);
		contentPane.add(lblNewLabel_1);
		
		id = new JTextField();
		id.setBounds(160, 75, 96, 18);
		contentPane.add(id);
		id.setColumns(10);
		
		JButton delete = new JButton("Delete");
		delete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int empId = Integer.parseInt(id.getText());
					String url = "jdbc:mysql://localhost:3306/kodnest";
		            String user = "root";
		            String password = "root";
		            Connection con = DriverManager.getConnection(url, user, password);
		            PreparedStatement ps = con.prepareStatement("Delete from employee where id = ?");
		            ps.setInt(1, empId);
		            int rows = ps.executeUpdate();
		            if (rows > 0) {
		                JOptionPane.showMessageDialog(null, "Employee deleted successfully!");
		                id.setText("");
		            } else {
		                JOptionPane.showMessageDialog(null, "Employee not found!");
		            }

		            ps.close();
		            con.close();
		            
					
				} catch(Exception e1) {
					e1.printStackTrace();
				}
	            
				
				
			}
		});
		delete.setBounds(97, 137, 77, 20);
		contentPane.add(delete);
		
		JButton back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Index index = new Index();
				index.setVisible(true);
				dispose();
			}
		});
		back.setBounds(248, 137, 77, 20);
		contentPane.add(back);

	}

}
