package com.logicalstatements;

import java.util.Scanner;

public class Days {

	public static void main(String[] args) {
		Scanner sd = new Scanner(System.in);
		System.out.println(" Enter the value");
		int d = sd.nextInt();
		System.out.println(Day(d));
		sd.close();
	}

	static String Day(int d) {
		return switch (d) {
		case 1 -> " Sunday";
		case 2 -> " Monday";
		case 3 -> " Tuesday";
		case 4 -> " wednesday";
		case 5 -> " Thursday";
		case 6 -> "Friday";
		case 7 -> "Saturday";
		default -> "Entered value is Invalid Da ";
		};
	}

}
