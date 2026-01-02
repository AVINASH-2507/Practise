package com.logicalstatements;

import java.util.Scanner;

public class TrafficLights {

	public static void main(String[] args) {
		Scanner se = new Scanner(System.in);
		System.out.println(" Enter a clolor ");
		String r = se.next();
		System.out.println(" color = " + r);
		switch (r) {
		case "Red" -> System.out.println(" Stop !");
		case "Green " -> System.out.println(" Go!");
		case "Yellow " -> System.out.println(" wait !");
		default -> System.out.println(" Not Available in Trafic lights ");
		}
		se.close();

	}

}
