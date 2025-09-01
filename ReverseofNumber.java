package com.codegnan.controlstatements;
import java.util.Scanner;
public class ReverseofNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
              Scanner scanner=new Scanner(System.in);
              System.out.println("Enter a number :");
              int number=scanner.nextInt();
              int originalNumber=number;
             int reversednumber=0;
             while(number!=0) {
            	 int reminder=number%10;
            	 reversednumber=reversednumber*10 + reminder;
            	 number /=10;
            	 
            	 
             }
              System.out.println("Reverse of a number : " +originalNumber    +"is"  +reversednumber );
              scanner.close();
              
              
	}

}
