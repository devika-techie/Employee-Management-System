package com.kodnest.employeemanagement;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.SystemColor;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Index extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Index frame = new Index();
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
	public Index() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(224, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbl = new JLabel("Employee Mangement System");
		lbl.setForeground(Color.RED);
		lbl.setBackground(new Color(255, 218, 185));
		lbl.setBounds(79, 0, 138, 29);
		contentPane.add(lbl);
		
		JButton btnAdd = new JButton("Add Employee");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Add().setVisible(true);
		        dispose();
			}
		});
		btnAdd.setBounds(22, 107, 123, 20);
		contentPane.add(btnAdd);
		
		JButton btnFetch = new JButton("Fetch Employee");
		btnFetch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Fetch().setVisible(true);
		        dispose();
				
			}
		});
		btnFetch.setForeground(new Color(0, 0, 0));
		btnFetch.setBackground(new Color(192, 192, 192));
		btnFetch.setBounds(22, 66, 123, 20);
		contentPane.add(btnFetch);
		
		JButton btnFetchAll = new JButton("Fetch All Employees");
		btnFetchAll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new FetchAll().setVisible(true);
		        dispose();
			}
		});
		btnFetchAll.setBounds(187, 66, 123, 20);
		contentPane.add(btnFetchAll);
		
		JButton btnDelete = new JButton("Delete Employee");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Delete().setVisible(true);
				 dispose();
			}
		});
		btnDelete.setBounds(187, 107, 123, 20);
		contentPane.add(btnDelete);
		
		JButton btnUpdate = new JButton("Update Employee");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Update().setVisible(true);
		        dispose();
			}
		});
		btnUpdate.setBounds(101, 147, 116, 20);
		contentPane.add(btnUpdate);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 204, 153));
		panel.setBounds(0, 0, 361, 29);
		contentPane.add(panel);

	}
}
