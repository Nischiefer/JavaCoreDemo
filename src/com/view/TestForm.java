package com.view;

import javax.swing.JButton;
import javax.swing.JFrame;

public class TestForm {
	public static void main(String[] args) {
		
		JFrame form = new JFrame();
		form.setSize(500, 400);
		form.setTitle("Test Form");
		
		form.setLayout(null);
		
		//create button
		JButton btn = new JButton("Save");
//		btn.setSize(100, 40);
		btn.setBounds(100,50,100,40);	//(x-axis, y-axis, width, height)
		form.add(btn);
		
		
		
		
		form.setVisible(true); //show form
		
	}

}
