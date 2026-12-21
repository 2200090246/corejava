package com.arrays;

import java.util.Scanner;

public class StringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String[] a = new String[5];
		System.out.println("before intializing values: ");
		for(int i=0;i<5;i++) {
			System.out.println(a[i]);
		}
		System.out.println("Initialize the array: ");
		for(int i=0;i<5;i++) {
			a[i] = sc.nextLine();
			
		}
		System.out.println("After initializing values: ");
		for(String n: a) {
			System.out.println(n);
		}
		sc.close();

	}

}
