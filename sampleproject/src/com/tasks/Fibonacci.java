package com.tasks;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int n1=0;
		int n2=1;
		System.out.print(n1+" "+n2);
		for(int i=3;i<=n;i++) {
			int ans = n1 + n2;
			System.out.print(" "+ans);
			n1 = n2;
			n2 = ans;
		}

	}

}
