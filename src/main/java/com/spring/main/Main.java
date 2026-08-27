package com.spring.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.model.Address;
import com.spring.model.Employee;

public class Main {

	public static void main(String[] args) {
		 ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
		 
		 Address add= context.getBean(Address.class);
		 System.out.println(add);
		 
		 Employee emp = context.getBean(Employee.class);
		 System.out.println(emp);
		 
	

	}

}
