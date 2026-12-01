package com.exception.handling;

import java.util.Scanner;

class InvalidAgeException extends Exception {
	public InvalidAgeException(String message) {
		super(message);
	}
}

class InvalidAmountException extends Exception {
	public InvalidAmountException(String message) {
		super(message);
	}
}

public class BusTicket {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Age : ");
		try {
			int age = sc.nextInt();
			if (age <= 0) {
				throw new InvalidAgeException("Invalid Age");
			}

			System.out.println("Age is Valid");
			System.out.println("Enter Payment Amount");
			double amount = sc.nextDouble();
			if (amount <= 0) {
				throw new InvalidAmountException("Amount not Valid");
			}
			System.out.println("Payment Successful");
			System.out.println("Ticket Booking Successful");
			System.out.println("Thankyou!!");

		} catch (InvalidAmountException e) {
			System.out.println(e.getMessage());
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
		}
	}
}
