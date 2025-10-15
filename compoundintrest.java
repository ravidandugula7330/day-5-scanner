package com.codegnan.fundamentals;
import java.util.Scanner;
public class compoundintrest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("enter the principal");
		double principal=scanner.nextDouble();
		
		System.out.println("enter the intrest in %:");
		double rate =scanner.nextDouble();
		
		System.out.println("enter the time in years:");
		double Time =scanner.nextDouble();
		
		double amount = principal * Math.pow((1 + rate / 100), Time);

        
        double compoundInterest = amount - principal;

        
        System.out.printf("Compound Interest: %.2f%n", compoundInterest);
        System.out.printf("Total Amount: %.2f%n", amount);

        scanner.close();
		
	}

}
