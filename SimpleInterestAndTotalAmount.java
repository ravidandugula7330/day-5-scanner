package com.codegnan.fundamentals;

import java.util.Scanner;

public class SimpleInterestAndTotalAmount{

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Principal amount: ");
		double principal = scanner.nextDouble();

		        // Input: Rate of Interest (%)
		System.out.println("Enter Rate of Interest (in %): ");
		double rate = scanner.nextDouble();

		        // Input: Time (in years)
		System.out.println("Enter Time (in years): ");
		double time = scanner.nextDouble();

		        // Calculate Simple Interest
		double interest = (principal * rate * time) / 100;

		        // Calculate Total Amount
		double totalAmount = principal + interest;

		        // Display results with 2 decimal places
		System.out.printf("Simple Interest: %.2f%n", interest);
		System.out.printf("Total Amount: %.2f%n", totalAmount);

		scanner.close();
		




}

}
	
	
	
		
		
		
		
		
		
		
		
		