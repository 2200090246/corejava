package com.java.arrays;

import java.util.Scanner;

public class Arraytest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a[] = new int[n];
		for(int i=0;i<n;i++) a[i] = sc.nextInt();
		for(int x: a) {
			System.out.print(x+" ");
		}
	}

}
