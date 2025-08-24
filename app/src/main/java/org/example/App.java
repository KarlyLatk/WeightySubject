package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Welcome to the Ounce Conversion Program!\n");

    while (true) {
      System.out.print("How many ounces do you have? ");
      try {

        String s = input.nextLine();
        int ounces = Integer.valueOf(s);
        if(s.isEmpty()){
          System.out.println("Blank values are not allowed. Please enter the number of ounces.");
        }
        else if(ounces >= 0) {
          Converter convert = new Converter();
          System.out.println("Thank you! Converting ounces to pounds.\n");
          System.out.println(ounces + " oz is equivalent to " + convert.toPoundsAndOunces(ounces));
          System.out.println(ounces + " oz is equivalent to " + convert.toPounds(ounces) + "\n");
          System.out.println("Thank you for using the OCP!");
          break;
        }
        else{
          System.out.println("Your input should be a positive number. Please enter the number of ounces.");
        }
      }
      catch(NumberFormatException n){
        System.out.println("That is not a number! Please enter the number of ounces.");
      }
    }

  }
}
