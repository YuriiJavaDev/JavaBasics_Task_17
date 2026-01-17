package com.yurii.pavlenko;

/**
 * Task 17: Flight tracking program.
 * Demonstrates advanced string formatting using templates.
 */
public class Task_17_App {
    public static void main(String[] args) {
        // 1. Create a variable for the flight number (primitive type)
        int flight = 747;

        // 2. Create a variable for the destination city (object type)
        String city = "Eilat";

        // 3. Format the message using String.format (Clean Code approach)
        // %d is a placeholder for the integer (flight)
        // %s is a placeholder for the string (city)
        String flightInfo = String.format("Flight %d to %s", flight, city);

        // 4. Output the final formatted string to the console
        System.out.println(flightInfo);
    }
}