package com.service;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;



import com.model.Customer;

public class CustomerServiceImpl implements CustomerService{

	@Override
	public void addCustomer(Customer cust) {			//sab methods .view bata call garne
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nisjava_db","root","$NisDB$1");
			String sql = "insert into customer(fname,lname,age,city)values(?,?,?,?)";
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1,cust.getFname());
			pstm.setString(2,cust.getLname());
			pstm.setInt(3,cust.getAge());
			pstm.setString(4,cust.getCity());
			
			pstm.execute();
			System.out.println("--------customer addded---------");
			
			
		} catch (Exception e) {		//Exception e matra rakhne

			e.printStackTrace();
		}
		
		
	}

	@Override
	public void deleteCustomer(int id) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nisjava_db","root","$NisDB$1");
			
			String sql = "delete from customer where id = "+id;
			Statement stm = con.createStatement();
			stm.execute(sql);
			System.out.println("-----------Customer Deleted------");
			
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		
	}

	@Override
	public List<Customer> getAllCustomer() {
		List<Customer> clist = new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nisjava_db","root","$NisDB$1");
			
			String sql = "select * from customer";
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery(sql);
			
			while(rs.next()) {
//				System.out.println("ID = " + rs.getInt("id"));
//				System.out.println("FNAME = " + rs.getString("fname"));
//				System.out.println("LNAME = " + rs.getString("lname"));
//				System.out.println("Age = " + rs.getInt("age"));
//				System.out.println("City = " + rs.getString("city"));
//				System.out.println("--------------");
				
				Customer c = new Customer();
				c.setId(rs.getInt("id"));
				c.setFname(rs.getString("fname"));
				c.setLname(rs.getString("lname"));
				c.setAge(rs.getInt("age"));
				c.setCity(rs.getString("city"));
				
				clist.add(c);
			}
			
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		return clist;
	}

	@Override
	public Customer getCustomerById(int id) {
		Customer c= null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nisjava_db","root","$NisDB$1");
			
			String sql = "select * from customer where id = "+ id;
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery(sql);
			
			if(rs.next()) {
				c = new Customer();
				
				c.setId(rs.getInt("id"));
				c.setFname(rs.getString("fname"));
				c.setLname(rs.getString("lname"));
				c.setAge(rs.getInt("age"));
				c.setCity(rs.getString("city"));
			}
			
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		return c;
	}

	@Override
	public void updateCostomer(Customer cust) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nisjava_db","root","$NisDB$1");
			String sql = "update customer set fname = ?,lname = ? ,age=?,city=? where id = ?";
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1,cust.getFname());
			pstm.setString(2,cust.getLname());
			pstm.setInt(3,cust.getAge());
			pstm.setString(4,cust.getCity());
			pstm.setInt(5,cust.getId());
			
			pstm.execute();
			System.out.println("--------customer Updated---------");
			
			
		} catch (Exception e) {		//Exception e matra rakhne

			e.printStackTrace();
		}
		
	}

	@Override
	public List<Customer> searchCustomer(String sdata) {
		List<Customer> clist = new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nisjava_db","root","$NisDB$1");
			
			String sql = "select * from customer where fname like '%"+sdata+"%' OR city like '%"+sdata+"%'  ";
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery(sql);
			
			while(rs.next()) {
//				System.out.println("ID = " + rs.getInt("id"));
//				System.out.println("FNAME = " + rs.getString("fname"));
//				System.out.println("LNAME = " + rs.getString("lname"));
//				System.out.println("Age = " + rs.getInt("age"));
//				System.out.println("City = " + rs.getString("city"));
//				System.out.println("--------------");
				
				Customer c = new Customer();
				c.setId(rs.getInt("id"));
				c.setFname(rs.getString("fname"));
				c.setLname(rs.getString("lname"));
				c.setAge(rs.getInt("age"));
				c.setCity(rs.getString("city"));
				
				clist.add(c);
			}
			
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		return clist;
	
	}

}
