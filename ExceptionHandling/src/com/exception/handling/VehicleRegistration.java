package com.exception.handling;

import java.util.Scanner;

class InvalidAgeEception extends Exception {
	public InvalidAgeEception(String message) {
		super(message);
	}
}

class InvalidLicenseNumberException extends Exception {
	public InvalidLicenseNumberException(String message) {
		super(message);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	public DrivingTestNotQualifiedException(String message) {
		super(message);
	}
}

class InsufficientAmountException extends Exception {
	public InsufficientAmountException(String message) {
		super(message);
	}
}

public class VehicleRegistration {

	int customerAge;
	String licenseNum;
	boolean TestDriving;
	double amount;

	public static void main(String[] args) {
		VehicleRegistration ob = new VehicleRegistration();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Age : ");

		ob.customerAge = sc.nextInt();

		try {
			if (ob.customerAge < 18) {
				throw new InvalidAgeEception("Invalid Age");
			}
			System.out.println("Your Eligible for Driving License");
			 sc.nextLine();
			System.out.println("Enter Your Driving License Number :");
			ob.licenseNum = sc.nextLine();

			if (ob.licenseNum.length() < 8) {
				throw new InvalidLicenseNumberException("Invalid Driving License Number");
			}
			System.out.println("Valid your Driving license");
			System.out.println("Enter Your TestQualification True or False : ");

			ob.TestDriving = sc.nextBoolean();

			if (!ob.TestDriving) {
				throw new DrivingTestNotQualifiedException("Your Not Qualified");
			}
			System.out.println("Your Qualified");
			System.out.println("Enter Payment Amount :");
			ob.amount = sc.nextDouble();
			if (ob.amount <= 1500) {
				throw new InsufficientAmountException("Insufficient Amount");
			}

			System.out.println("Registration successful!!");

		} catch (InsufficientAmountException e) {
			System.out.println(e.getMessage());
		} catch (DrivingTestNotQualifiedException e) {
			System.out.println(e.getMessage());
		} catch (InvalidLicenseNumberException e) {
			System.out.println(e.getMessage());
		}

		catch (InvalidAgeEception e) {
			System.out.println(e.getMessage());
		}

	}

}
