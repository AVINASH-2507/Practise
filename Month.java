package com.logicalstatements;

import java.util.Scanner;

public class Month {

	public static void main(String[] args) {

		Scanner sd = new Scanner(System.in);
		System.out.println("Enter the value ");
		int a = sd.nextInt();
		System.out.println(Month(a));
		sd.close();
	}

	static String Month(int a) {
		return switch (a) {
		
		case 1 -> " January";
		case 2 -> "February";
		case 3 -> " March";
		case 4 -> " April";
		case 5 -> " May";
		case 6 -> " June";
		case 7 -> " July";
		case 8 -> " August";
		case 9 -> " September";
		case 10 -> " October ";
		case 11 -> " November";
		case 12 -> " December ";
		default -> " Entered valued us Invalid ";
		};
	}

}
