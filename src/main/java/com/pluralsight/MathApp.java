package com.pluralsight;

public class MathApp {
    public static void main(String[] args){

        //let's declare a variable//;

        double bobSalary = 15650.95;
        double garySalary = 22430.50;
        double highestSalary = Math.max(bobSalary, garySalary);
        System.out.println("Highest salary is: $" + highestSalary);


        //let's declare a variable//

        double carPrice = 35000;
        double truckPrice = 50000;
        double smallestPrice = Math.min(carPrice, truckPrice);
        System.out.println("Smallest price is: $" + smallestPrice);

        //let's find and display the area of a circle whose radius is 7.25//

        double radius = 7.25;
        double area = Math.PI * radius * radius;
        System.out.println("Area of the circle is: " + area);

        //let's find and display the square root of a variable set to 5.0//

        double number = 25;
        double squareRootNumber = Math.sqrt(number);
        System.out.println("Square Root is: " + squareRootNumber);

        //let's find and display distance between the points (5, 10) and (85, 50)//

        double x1 = 5, y1 = 10;
        double x2 = 85, y2 = 50;
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("Distance is: " + distance);

        //let's find and display the absolute (positive) value of a variable after set to -3.8

        double x = -3.8;
        double absoluteValue = Math.abs(x);
        System.out.println("Absolute value is: " + absoluteValue);

        //let's find and display a random number between 0 and 1
        //import random//
        double a = 0, b = 1;
        double randomNumber = Math.random();
        System.out.println("Random number is: " + randomNumber);


        //let's find how many minutes are in 24 days//
        int days = 24;
        int minutes = days * 24 * 60;
        System.out.println("There" + " " + "is" + " " + minutes + " " + "minutes" + " " + "in" + " " + days + " " + "days");

        //let's find how many milliseconds are in 24 days//
        int day = 24;
        long milliseconds = days * 24L * 60 * 60 * 1000;
        System.out.println("There" + " " + "is" + " " +  milliseconds + " " + "milliseconds" + " " + "in" + " " + days + " " + "days");


    }
}

