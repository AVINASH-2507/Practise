package com.logicalstatements;

import java.util.Scanner;

public class Multiply {

	public static void main(String[] args) {

		Scanner se = new Scanner(System.in);
		System.out.println("enter a value ");
		int a = se.nextInt();
		for (int i = 1; i <= 10; i++) {
			System.out.println(a * i);
		}
		se.close();
	}

}
