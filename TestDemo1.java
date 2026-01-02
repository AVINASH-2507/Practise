package com.logicalstatements;

import java.util.Scanner;

public class TestDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	int a = sc.nextInt();
	if(a>18)
		System.out.println("Eligible for voting Application");
	else
		System.out.println("Not Eligible ");
	sc.close();
	}

}
