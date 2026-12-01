package com.exception.handling;

import java.util.Scanner;

public class ExceptionHandle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {
			int totalmarks = 100;
			int count = 0;
			int avg = totalmarks / count;
			System.out.println(avg);
		} catch (ArithmeticException e) {
			System.out.println("Arthimatic Exception");
		}

		try {
			int[] arr = { 1, 2, 3 };
			System.out.println(arr[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException!");
		}
		
		try {
			String name = "Tharun";
			System.out.println(name.charAt(10));
		}catch(StringIndexOutOfBoundsException e) {
			System.out.println("StringIndexOutOfBoundsException!");
		}
		
		try {
			String name = null;
			System.out.println(name.length());
		}catch(NullPointerException e) {
			System.out.println("NullPointerException!");
		}
		
		try {
			System.out.println("Eneter a your marks: ");
			int studentmarks = sc.nextInt();
			System.out.println(studentmarks);
		}catch(java.util.InputMismatchException e) {
			System.out.println("InputMismatchException!");
		}
	}
}
