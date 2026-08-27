package com.spring.model;

public class Employee {
	private int id;
	private String name, gender;
	private Address address;
	
	public Employee(int id, String name, String gender, Address address) {
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.address = address;
		System.out.println("Employee Parameter Constructor");
	}
	public Employee() {
		System.out.println("Employee Default Constructor");
	}
	public void setId(int id) {
		this.id = id;
		System.out.println("set Id");
	}
	public int getId() {
		return id;
	}
	public void setName(String name) {
		this.name = name;
		System.out.println("set name");
	}
	public String getName() {
		return name;
	}
	public void setGender(String gender) {
		this.gender = gender;
		System.out.println("set gender");
	}
	public String getGender() {
		return gender;
	}
	public void setAddress(Address address) {
		this.address = address;
		System.out.println("set address");
	}
	public Address getAddress() {
		return address;
	}
	public String toString() {
		return "Employee [id = "+id+", name = "+name+", gender = "+gender+", address = "+address+"]";
	}
	
}
