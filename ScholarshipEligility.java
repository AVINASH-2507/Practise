package com.logicalstatements;
import java.util.Scanner;

public class ScholarshipEligility {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the A value ...!");
		int a = sc.nextInt();
		System.out.println("Enter the B value ...!");
		int b= sc.nextInt();
		if(a>=75 && a<=100 && b>=60 && b<=100)
			System.out.println("Eligible for a Scholarship ...!");
		else
			System.out.println("Not Eligible for Scholarship ");
		sc.close();
	}

}
