package com.logicalstatements;

import java.util.Scanner;

public class Switch {
	// Nested switch

	public static void main(String[] args) {
		Scanner sd = new Scanner(System.in);
		System.out.println("Enter the Catalog ..");
		String ctg = sd.next();
		System.out.println("" + ctg);
		switch (ctg) {
		case "fruit": {
			System.out.println(" Enter the fruit items ");
			int n = sd.nextInt();
			switch (n) {
			case 1 -> System.out.println(" orange per 1kg is 120 ₹");
			case 2 -> System.out.println("banana per 12 pieces is 70₹");
			case 3 -> System.out.println(" Apple per 1 kg is 200 ₹ ");
			case 4 -> System.out.println(" Avacado per 1 is 70 ₹");
			case 5 -> System.out.println(" Grapes per 1 kg is 70 ₹");
			default -> System.out.println(" entered fruit is not available ");
			}
		}
			break;
		case "veg": {
			System.out.println(" Enter the veg items ");
			int d = sd.nextInt();
			switch (d) {
			case 1 -> System.out.println(" Spinach per 1 katta is 20 ₹");
			case 2 -> System.out.println("tomato per 1kg is 70₹");
			case 3 -> System.out.println(" onion per 1 kg is 20 ₹ ");
			case 4 -> System.out.println(" beerakaya  per 1kg is 70 ₹");
			case 5 -> System.out.println(" brinjal per 1 kg is 80 ₹");
			default -> System.out.println(" entered veg is not available ");
			}
		}
			break;
		case "nonveg": {
			System.out.println(" Enter the Non-veg items ");
			int e = sd.nextInt();
			switch (e) {
			case 1 -> System.out.println(" Mutton per 1 kg is 800 ₹");
			case 2 -> System.out.println("chicken per 1kg is 270₹");
			case 3 -> System.out.println(" chicken skinless per 1 kg is 300 ₹ ");
			case 4 -> System.out.println(" liver  per 1kg is 200 ₹");
			case 5 -> System.out.println(" boti per 1 kg is 380 ₹");
			default -> System.out.println(" entered Non-veg is not available ");
			}
		}
			break;
		case "snacks": {
			System.out.println(" Enter the items ");
			int d = sd.nextInt();
			switch (d) {
			case 1 -> System.out.println(" Chicken popcorn per 1 pack is 250 ₹");
			case 2 -> System.out.println("crispy chicken bucket is 700₹");
			case 3 -> System.out.println(" chicken 65 is 60 ₹ ");
			case 4 -> System.out.println(" chicken lolypop per 1 is 70 ₹");
			default -> System.out.println(" entered item is not available in list ");

			}
		}
			System.out.println("Entered catalog is not available in list ");
			sd.close();
		}
	}
}
