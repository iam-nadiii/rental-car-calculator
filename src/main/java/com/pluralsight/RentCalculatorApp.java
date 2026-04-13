package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class RentCalculatorApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Naod's Car Rental");
        System.out.println("Our basic car rental starts at 29.99/day.");
        System.out.println("Additional items:");
        System.out.println(" Electronic Toll tag = $3.95/day");
        System.out.println(" GPS assistance = $2.95/day");
        System.out.println(" Electronic Toll tag = $3.95/day");
        System.out.println();


        System.out.println("Pick up date: ");
        String pickUpDate = input.next();
        input.nextLine();

        System.out.println(("Number of days for the rental: "));
        int numOfDays = input.nextInt();

        System.out.println("Do you want an electronic toll tag at $3.95 a day?" +
                "Enter (yes/no): ");
        String wantTollTag = input.next();

        System.out.println("Do you want GPS at $2.95 a day? (yes/no): ");
        String wantGPS = input.next();

        System.out.println("Do you want a roadside assistance? (yes/no): ");
        String wantRoadSideAssist = input.next();

        System.out.println("Enter your age: ");
        int age = input.nextInt();

        double totalRent = rentCalculator(numOfDays, wantTollTag, wantGPS, wantRoadSideAssist, age);

        System.out.printf("Your total rent will be $%.2f will all taxes incorportated.", totalRent);

    }

    static double rentCalculator(int numOfDays, String wantTollTag, String wantGPS, String wantRoadSideAssist, int age) {
        double rent = numOfDays * 29.99;
        if (wantTollTag.equalsIgnoreCase("yes")){
            rent = rent + numOfDays * 3.95;
        }
        if (wantGPS.equalsIgnoreCase("yes")){
            rent = rent + numOfDays * 2.95;
        }
        if (wantRoadSideAssist.equalsIgnoreCase("yes")){
            rent = rent + numOfDays * 3.95;
        }
        if (age < 25){
            rent = rent + rent * 0.3;
        }

        return rent;
    }


}


