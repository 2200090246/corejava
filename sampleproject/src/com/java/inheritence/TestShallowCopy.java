package com.java.inheritence;

import java.util.Scanner;

class Address{
	String city;

	public Address(String city) {
		
		this.city = city;
	}
	
}
class Student implements Cloneable{
	int roll_number;
	String name;
	Address address;
	public Student(int roll_number, String name, Address address) {
		super();
		this.roll_number = roll_number;
		this.name = name;
		this.address = address;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	public void studentInfo() {
		System.out.println(roll_number +" Details");
		System.out.println("Student Name: "+name);
		System.out.println("Student Address: "+address.city);
	}
}
public class TestShallowCopy {


	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Address a = new Address("hyderabad");
		Student s1 = new Student(1,"mahesh",a);
		s1.studentInfo();
		Student s2 =(Student) s1.clone();
		s2.studentInfo();
		s2.roll_number=2;
		s2.name="Subhu";
		s2.address.city="Banglore";
		System.out.println("*******After Update********");
		s2.studentInfo();
		s1.studentInfo();
		
	}

}
