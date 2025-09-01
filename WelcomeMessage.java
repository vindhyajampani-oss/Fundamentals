package com.codegnan.controlstatements;
import java.util.Scanner;
public class WelcomeMessage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner=new Scanner(System.in);
		 System.out.println("Enter your city name : ");
		 String city=scanner.next();
		 if(city.equalsIgnoreCase("hyderabad")) {
			 System.out.println("Hello Sunrisers.....Adaab ");
		 }else {
			 if(city.equalsIgnoreCase("chennai")) {
				 System.out.println("Hello CSK.....Vanakam");
			 }else {
				 if(city.equalsIgnoreCase("Bangalore")) {
					 System.out.println("Hello RCB fans    EE SALA CUP NAMDE");
				 }else {
					 System.out.println("Enter valid city name ");
				 }
			 }
		 }
		 scanner.close();
	}

}
