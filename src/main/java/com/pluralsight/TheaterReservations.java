package com.pluralsight;

// Import the Scanner class to read user input
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        // Step 1: Initialize Scanner for user input

        Scanner scanner = new Scanner(System.in);

        // Step 2: Prompt for the customer's full name

        System.out.print("Please enter your name: ");
        String fullName = scanner.nextLine();

        // Step 3: Prompt for the date of the show

        System.out.print("What date will you be coming (MM/dd/yyyy): ");
        String showDate = scanner.nextLine();

        // Step 4: Prompt for the number of tickets

        System.out.print("How many tickets would you like? ");

        int numberOfTickets = 0;
        while (numberOfTickets <= 0) {
            if (scanner.hasNextInt()) {
                numberOfTickets = scanner.nextInt();
                if (numberOfTickets <= 0) {
                    System.out.println("Error: Number of tickets must be at least 1.");
                    System.out.print("How many tickets would you like? ");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a number.");
                System.out.print("How many tickets would you like? ");
                scanner.next(); // Consume the invalid input to prevent an infinite loop
            }
        }
        scanner.nextLine(); // Consume the leftover newline character after reading the integer

        // Close the scanner as we have finished taking input.
        scanner.close();

        // Step 5: Process the full name to extract Last Name and First Name

        int spaceIndex = fullName.indexOf(" ");
        String firstName = "";
        String lastName = "";

        if (spaceIndex != -1) { // If a space is found, assume "FirstName LastName" format
            firstName = fullName.substring(0, spaceIndex); // Part before the first space
            lastName = fullName.substring(spaceIndex + 1); // Part after the first space
        } else { // If no space, assume the entire input is a single name
            firstName = fullName;
            lastName = ""; // Or you could set lastName = fullName if that makes more sense for single name
        }

        // Step 6: Construct the confirmation message

        String ticketWord = (numberOfTickets == 1) ? "ticket" : "tickets";

        // Display the confirmation message in the specified format.
        // Example: "3 tickets reserved for 2023-05-13 under Johnson, Geri"
        System.out.printf("%d %s reserved for %s under %s, %s\n",
                numberOfTickets, ticketWord, showDate, lastName, firstName);
    }
}
