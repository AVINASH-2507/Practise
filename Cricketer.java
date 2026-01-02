package com.logicalstatements;

import java.util.Scanner;

public class Cricketer {

	public static void main (String args []) {
		System.out.println("Enter jersy number ");
		Scanner sd = new Scanner(System.in);
		int d = sd.nextInt();
		System.out.println("jersey number = "+d);
		
		switch(d){
		case 10 -> System.out.println(" God of Cricketer  Sachin");
		case 18 -> System.out.println("Wild fire (king kohli)");
		case 45 -> System.out.println("Hitman Rohit ");
		case 8 -> System.out.println("Ravindra Jadeja ");
		case 1 -> System.out.println("K.L. Rahul");
		case 333 -> System.out.println(" legend gayle");
		default -> System.out.println("Invalid jersey number ");
		
		}
		sd.close();
	}
}
