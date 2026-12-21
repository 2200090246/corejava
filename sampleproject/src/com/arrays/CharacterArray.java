package com.arrays;

import java.util.Scanner;

public class CharacterArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Character[] a = new Character[5];
		System.out.println("before intializing values: ");
		for(int i=0;i<5;i++) {
			System.out.println(a[i]);
		}
		System.out.println("Initialize the array: ");
		for(int i=0;i<5;i++) {
			a[i] = sc.next().charAt(0);
			
		}
		System.out.println("After initializing values: ");
		for(Character n: a) {
			System.out.println(n);
		}
		sc.close();

	}

}
