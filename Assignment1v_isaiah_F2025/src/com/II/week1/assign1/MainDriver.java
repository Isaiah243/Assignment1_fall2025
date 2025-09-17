package com.II.week1.assign1;

import java.util.Scanner;

public class MainDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

    
        GradeCalculator gradeCalculator = new GradeCalculator();
        System.out.print("Enter your percentage grade: ");
        double percentage = scanner.nextDouble();
        System.out.println("Your Grade: " + gradeCalculator.calculateGrade(percentage));

  
        MilesToKilometersConverter milesConverter = new MilesToKilometersConverter();
        System.out.print("Enter miles to convert to kilometers: ");
        double miles = scanner.nextDouble();
        System.out.println(miles + " miles = " + milesConverter.convert(miles) + " kilometers");

     
        LitersToGallonsConverter litersConverter = new LitersToGallonsConverter();
        System.out.print("Enter liters to convert to gallons: ");
        double liters = scanner.nextDouble();
        System.out.println(liters + " liters = " + litersConverter.convert(liters) + " gallons");

   
        CurrencyConverter currencyConverter = new CurrencyConverter();
        System.out.print("Enter amount in CAD to convert to USD: ");
        double cad = scanner.nextDouble();
        System.out.println(cad + " CAD = " + currencyConverter.convertCADtoUSD(cad) + " USD");

        scanner.close();
    }
}
