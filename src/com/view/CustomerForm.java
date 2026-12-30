package com.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.model.Customer;
import com.service.CustomerService;
import com.service.CustomerServiceImpl;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CustomerForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField fnameTxt;
	private JTextField lnameTxt;
	private JTextField ageTxt;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CustomerForm frame = new CustomerForm();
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
	public CustomerForm() {
		setTitle("Customer Form");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 471, 422);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 135, 135));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Customer Details");
		lblNewLabel.setFont(new Font("Lucida Grande", Font.PLAIN, 20));
		lblNewLabel.setBounds(117, 6, 184, 23);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("First Name");
		lblNewLabel_1.setBounds(74, 72, 84, 16);
		contentPane.add(lblNewLabel_1);
		
		fnameTxt = new JTextField();
		fnameTxt.setBounds(206, 69, 184, 21);
		contentPane.add(fnameTxt);
		fnameTxt.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Last Name");
		lblNewLabel_2.setBounds(74, 131, 72, 16);
		contentPane.add(lblNewLabel_2);
		
		lnameTxt = new JTextField();
		lnameTxt.setBounds(206, 126, 184, 26);
		contentPane.add(lnameTxt);
		lnameTxt.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Age");
		lblNewLabel_3.setBounds(74, 180, 61, 16);
		contentPane.add(lblNewLabel_3);
		
		ageTxt = new JTextField();
		ageTxt.setBounds(206, 175, 184, 26);
		contentPane.add(ageTxt);
		ageTxt.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("City");
		lblNewLabel_4.setBounds(74, 234, 61, 16);
		contentPane.add(lblNewLabel_4);
		
		JComboBox<String> cityTxt = new JComboBox<>();
		cityTxt.setModel(new DefaultComboBoxModel<String>(new String[] {"Select", "KTM", "Pokhara", "Dharan", "Delhi", "Dhangadhi", "Butwal"}));
		cityTxt.setBounds(206, 230, 184, 27);
		contentPane.add(cityTxt);


		
		JButton btnNewButton = new JButton("Add Customer");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//input Validation
				if(fnameTxt.getText().isBlank()) {
					JOptionPane.showMessageDialog(fnameTxt,"First Name is required!!!");
					return;
				}
				if(lnameTxt.getText().isBlank()) {
					JOptionPane.showMessageDialog(lnameTxt,"Last Name is required!!!");
					return;
				}
				if(ageTxt.getText().isBlank()) {
					JOptionPane.showMessageDialog(ageTxt,"Age is required!!!");
					return;
				}
				if (cityTxt.getSelectedIndex() <= 0) {
				    JOptionPane.showMessageDialog(cityTxt, "City is required!!!");
				    return;
				}
				
				
				Customer c= new Customer();
				c.setFname(fnameTxt.getText());
				c.setLname(lnameTxt.getText());
				c.setAge(Integer.parseInt(ageTxt.getText()));
				c.setCity(cityTxt.getSelectedItem().toString());
				
				CustomerService service = new CustomerServiceImpl();
				service.addCustomer(c);
				
				JOptionPane.showMessageDialog(null,"added Success");
				
				
			}
		});
		btnNewButton.setBounds(143, 291, 158, 41);
		contentPane.add(btnNewButton);

	}
}
