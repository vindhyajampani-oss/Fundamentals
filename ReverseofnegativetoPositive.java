package com.codegnan.controlstatements;
import java.util.Scanner;

public class ReverseofnegativetoPositive {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number :");
        int number = scanner.nextInt();

        int originalNumber = number;
        // Make number positive if it's negative
        if (number < 0) {
            number = -number;
        }

        int reversedNumber = 0;

        while (number != 0) {
            int remainder = number % 10;
            reversedNumber = reversedNumber * 10 + remainder;
            number /= 10;
        }

        System.out.println("Reverse of " + originalNumber + " is " + reversedNumber);
        scanner.close();
    }
}

		        

