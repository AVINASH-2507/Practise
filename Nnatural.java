package com.logicalstatements;

import java.util.Scanner;

public class Nnatural {

	public static void main(String[] args) {
		Scanner se = new Scanner(System.in);
		int n=se.nextInt();
		for(int i=0;i<=n;i++) {
			double res = (i*(i+1))/2;
			System.out.println(res);
		}
	}

}
