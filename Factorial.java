package com.logicalstatements;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// Factorial
		System.out.println("Enter Factorial");
		Scanner a = new Scanner(System.in);
		int n = a.nextInt();
		int res = 1;
		for (int i = 1; n>= 1; i--) {
			res = res * i;
			System.out.println(res);
		}
		a.close();
	}

}
