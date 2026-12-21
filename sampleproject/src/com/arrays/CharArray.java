package com.arrays;

import java.util.Scanner;

public class CharArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char[] a = new char[5];
		System.out.println("before intializing values: ");
		for (int i = 0; i < 5; i++) {
			System.out.println(a[i]);
		}
		System.out.println("Initialize the array: ");
		for (int i = 0; i < 5; i++) {
			a[i] = sc.nextLine().charAt(0);

		}
		System.out.println("After initializing values: ");
		for (char n : a) {
			System.out.println(n);
		}
		sc.close();
	}

}
