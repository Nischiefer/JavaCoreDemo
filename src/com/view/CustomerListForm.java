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

public class CustomerListForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JLabel lblNewLabel;
	private JTextField searchTxt;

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
		setBounds(100, 100, 574, 433);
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
		btnNewButton.setBounds(213, 330, 144, 37);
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
		displayData();

	}
	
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
