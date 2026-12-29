package com.service;

import java.util.List;

import com.model.Customer;

public interface CustomerService {
	
	void addCustomer(Customer cust);
	void deleteCustomer(int id);
	List<Customer> getAllCustomer();
	
	Customer getCustomerById(int id);
	
	void updateCostomer(Customer cust);
	List<Customer> searchCustomer(String sdata);
	
	
}
