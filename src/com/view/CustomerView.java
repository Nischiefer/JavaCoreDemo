package com.view;

import java.util.Scanner;

import com.model.Customer;
import com.service.CustomerService;
import com.service.CustomerServiceImpl;

public class CustomerView {
	public static void main(String[] args) {
		
//		add();
//		deleteCustomer();
//		getAll();
		updateBtn();
		
	}
	
	
	//add customer
	 static void add() {
		
		 CustomerService service = new CustomerServiceImpl(); 
		 
		 Scanner sc = new Scanner(System.in);
		 char flag ='y';
		 do {
		 
			 Customer c = new Customer();
		 
			 System.out.println("Enter fname:");
			 c.setFname(sc.next());
		 
			 System.out.println("Enter Last name: ");
			 c.setLname(sc.next());
		 
			 System.out.println("Enter age");
		 
			 c.setAge(sc.nextInt());
		 
			 System.out.println("Enter City");
			 c.setCity(sc.next());
		 
			 service.addCustomer(c);
			 
			 System.out.println("Do you want to add more?? : y/n ");
			 flag = sc.next().charAt(0);
		 }while(flag =='y'); 
		 sc.close();
	}
	 
	 
	 //display all customer
	 static void getAll() {
		 CustomerService service = new CustomerServiceImpl();
		 
		 service.getAllCustomer();
	 }
	 
	 //delete customer
	 static void deleteCustomer() {
		 
		 CustomerService service = new CustomerServiceImpl();
		 
		 System.out.println("Enter the ");
		 
		 service.deleteCustomer(2);
	 }
	 
	 //update customer
	 static void updateBtn() {
		 CustomerService service = new CustomerServiceImpl();
		 Customer c = service.getCustomerById(3);
		 
		 c.setAge(65);
		 c.setCity("Butwal");
		 
		 service.updateCustomer(c);
		 
	 }
	 
}
