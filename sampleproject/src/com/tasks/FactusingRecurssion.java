package com.tasks;

import java.util.Scanner;

public class FactusingRecurssion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int ans = fact(n);
		System.out.println("Factorial of "+n+" is "+ans);

	}
	public static int fact(int n) {
		if(n==0 || n==1) {
			return 1;
		}
		
		return n * fact(n -1 );
	}

}
