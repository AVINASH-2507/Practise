package com.logicalstatements;

import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		Scanner sr = new Scanner(System.in);
		System.out.println(" Enter the Number ");
		int a = sr.nextInt();
		switch (a % 2) {
		case 0:
			System.out.println("Even Number ");
		case 1:
			System.out.println(" Odd Number ");
		}
		sr.close();
	}

}
