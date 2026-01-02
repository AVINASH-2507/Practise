package com.logicalstatements;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		Scanner se = new Scanner(System.in);
		System.out.println(" Enter the A value ");
		int a = se.nextInt();
		System.out.println(" Enter the B value ");
		int b = se.nextInt();
		System.out.println(" Enter the symbol ");
		char sym = se.next().charAt(0);
		switch (sym) {
		case '+' -> System.out.println(a + b);
		case '-' -> System.out.println(a - b);
		case '*' -> System.out.println(a * b);
		case '/' -> System.out.println(a / b);
		case '%' -> System.out.println(a % b);
		default -> System.out.println(" Not Vald ");
		}
		se.close();
	}

}
