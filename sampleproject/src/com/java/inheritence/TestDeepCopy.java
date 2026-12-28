package com.java.inheritence;

import java.util.Scanner;

class Addresss{
	String city;

	public Addresss(String city) {
		super();
		this.city = city;
	}

	public Addresss(Addresss address) {
		// TODO Auto-generated constructor stub
		this.city=address.city;
	}
	
}
class Employee{
	int empId;
	String empName;
	Addresss address;
	public Employee(int empId, String empName, Addresss address) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.address = address;
	}
	public Employee(Employee e) {
		// TODO Auto-generated constructor stub
		this.empId=e.empId;
		this.empName=e.empName;
		this.address=new Addresss(e.address);
	}
	public void employeeInfo() {
		System.out.println("*********"+empId+" Details**********");
		System.out.println("Employee Name: "+empName);
		System.out.println("Employee Address: "+address.city);
	}
}
public class TestDeepCopy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Addresss a = new Addresss("Hyderabad");
		
		Employee e = new Employee(1,"mahesh",a);
		e.employeeInfo();
		Employee e1 = new Employee(e);
		e1.employeeInfo();
		e1.empId=2;
		e1.empName="Subhu";
		e1.address.city="Nandigama";
		e1.employeeInfo();
		e.employeeInfo();

	}

}
