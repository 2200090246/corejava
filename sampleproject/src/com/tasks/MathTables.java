package com.tasks;

import java.util.Scanner;

public class MathTables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Which Table you want to print");
		int n = sc.nextInt();
		System.out.println("Hw many Times you want to print");
		int n1 = sc.nextInt();
		for(int i=1;i<=n1;i++) {
			System.out.println(n+" * "+i+" = "+(n * i));
		}

	}

}
