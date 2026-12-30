package com.view;

import java.awt.EventQueue;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.model.Customer;
import com.service.CustomerService;
import com.service.CustomerServiceImpl;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.print.PrinterException;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.DialogTypeSelection;


public class CustomerListForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JLabel lblNewLabel;
	private JTextField searchTxt;
	private JTextField fnameTxt;
	private JTextField lnameTxt;
	private JTextField ageTxt;
	private int id;
	private JButton btnNewButton_5;
	
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CustomerListForm frame = new CustomerListForm();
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
	public CustomerListForm() {
		setTitle("Customer List");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 836, 463);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(70, 70, 442, 231);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Id", "F Name", "L Name ", "City", "Age"
			}
		));
		scrollPane.setViewportView(table);
		
		btnNewButton = new JButton("Delete!");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(table.getSelectedRow()<0) {
					JOptionPane.showMessageDialog(null, "Select any row");
					return;
				}
				
				int srow = table.getSelectedRow();
				int id = (int)table.getModel().getValueAt(srow, 0);
				
				CustomerService service  = new CustomerServiceImpl();
				service.deleteCustomer(id);
				
				JOptionPane.showMessageDialog(null, "Deleted Successful");
				//display data after deleted 
				displayData();
				
			}
		});
		btnNewButton.setBounds(129, 330, 144, 37);
		contentPane.add(btnNewButton);
		
		btnNewButton_1 = new JButton("Add New");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				new CustomerForm().setVisible(true);
				
			}
		});
		btnNewButton_1.setBounds(70, 21, 144, 37);
		contentPane.add(btnNewButton_1);
		
		btnNewButton_2 = new JButton("Refresh");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				displayData();
			}
		});
		btnNewButton_2.setBounds(226, 25, 117, 29);
		contentPane.add(btnNewButton_2);
		
		lblNewLabel = new JLabel("Search");
		lblNewLabel.setBounds(365, 30, 61, 16);
		contentPane.add(lblNewLabel);
		
		searchTxt = new JTextField();
		searchTxt.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				
				String sdata = searchTxt.getText().trim();
				
				CustomerService service = new CustomerServiceImpl();
				List<Customer> clist  = service.searchCustomer(sdata);
				
				DefaultTableModel tmodel = (DefaultTableModel)table.getModel();
				tmodel.setRowCount(0);//reset table data
				
				for(Customer c : clist) {
					tmodel.addRow(new Object[] {c.getId(),c.getFname(),c.getLname(),c.getCity(),c.getAge()});
				}
				
				
				
			}
		});
		searchTxt.setBounds(413, 25, 130, 26);
		contentPane.add(searchTxt);
		searchTxt.setColumns(10);
		
		fnameTxt = new JTextField();
		fnameTxt.setBounds(642, 106, 130, 26);
		contentPane.add(fnameTxt);
		fnameTxt.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("First Name");
		lblNewLabel_1.setBounds(556, 111, 90, 16);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Last Name");
		lblNewLabel_1_1.setBounds(556, 149, 90, 16);
		contentPane.add(lblNewLabel_1_1);
		
		lnameTxt = new JTextField();
		lnameTxt.setColumns(10);
		lnameTxt.setBounds(642, 144, 130, 26);
		contentPane.add(lnameTxt);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Age");
		lblNewLabel_1_1_1.setBounds(568, 197, 90, 16);
		contentPane.add(lblNewLabel_1_1_1);
		
		ageTxt = new JTextField();
		ageTxt.setColumns(10);
		ageTxt.setBounds(642, 192, 130, 26);
		contentPane.add(ageTxt);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("City");
		lblNewLabel_1_1_1_1.setBounds(556, 241, 90, 16);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		JComboBox<String> cityTxt = new JComboBox<>();
		cityTxt.setModel(new DefaultComboBoxModel<String>(new String[] {"Select", "KTM", "Pokhara", "Dharan", "Delhi", "Dhangadhi", "Butwal"}));
		cityTxt.setBounds(642, 242, 130, 37);
		contentPane.add(cityTxt);

		
		JButton btnNewButton_3 = new JButton("Update");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Customer c = new Customer();
				
				c.setId(id);
				c.setFname(fnameTxt.getText());
				c.setLname(lnameTxt.getText());
				c.setAge(Integer.parseInt(ageTxt.getText()));
				c.setCity(cityTxt.getSelectedItem().toString());
				
				
				CustomerService service = new CustomerServiceImpl();
				service.updateCustomer(c);
				
				JOptionPane.showMessageDialog(null, "Update Successful");
				
				//display data after delete 
				displayData();
				
				//Clearing the Form After the update!!
				fnameTxt.setText("");
				lnameTxt.setText("");
				ageTxt.setText("");
				cityTxt.setSelectedIndex(0);
				id = 0;
				
			}
		});
		btnNewButton_3.setBounds(599, 322, 144, 45);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Edit");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(table.getSelectedRow()<0) {
					JOptionPane.showMessageDialog(null,"Select any row");
					return;
				}

				int srow = table.getSelectedRow();
				id = (int)table.getModel().getValueAt(srow, 0);
				
				fnameTxt.setText(table.getModel().getValueAt(srow, 1).toString());
				lnameTxt.setText(table.getModel().getValueAt(srow, 2).toString());
				ageTxt.setText(table.getModel().getValueAt(srow, 4).toString());
				cityTxt.setSelectedItem(table.getModel().getValueAt(srow, 3));
				
			}
			
		});
		btnNewButton_4.setBounds(324, 326, 144, 45);
		contentPane.add(btnNewButton_4);
		
		btnNewButton_5 = new JButton("Print");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					PrintRequestAttributeSet attr = new HashPrintRequestAttributeSet();
					attr.add(DialogTypeSelection.NATIVE);
					table.print(JTable.PrintMode.FIT_WIDTH, null, null, true, attr, true);
				} catch (PrinterException e1) {
					JOptionPane.showMessageDialog(null, "Print failed: " + e1.getMessage());
					e1.printStackTrace();
				}
			} // <-- closes actionPerformed
		}); // <-- closes addActionListener
		btnNewButton_5.setBounds(249, 379, 117, 29);
		contentPane.add(btnNewButton_5);
		displayData();

	} // <-- closes CustomerListForm() constructor


	
	//display db data in Jtable
	void displayData() {
		
		CustomerService service = new CustomerServiceImpl ();
		List<Customer> clist = service.getAllCustomer();
		
		DefaultTableModel tmodel = (DefaultTableModel)table.getModel();
		tmodel.setRowCount(0);//reset table data
		
		for(Customer c : clist) {
			tmodel.addRow(new Object[] {c.getId(),c.getFname(),c.getLname(),c.getCity(),c.getAge()});
		}
	}
}
