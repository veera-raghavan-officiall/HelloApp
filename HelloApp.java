/**
 * HelloApp.java - An interactive Java application that accepts multiple 
 * names from the console until the user types 'exit'.
 *
 * This is the seventh step (UC7) in the HelloApp journey. This version 
 * uses the Scanner class to read user input dynamically. It collects 
 * names in a loop and joins them into a single greeting.
 *
 * @author Veera Raghavan
 * @version 7.0
 */

import java.util.Scanner;

public class HelloApp {
    public static void main(String[] args) {
        // Create a Scanner object to read from standard input (keyboard)
        Scanner input = new Scanner(System.in);
        StringBuilder namesBuilder = new StringBuilder();

        System.out.println("Enter names to greet (type 'exit' to finish):");

        while (true) {
            System.out.print("Enter Name: ");
            String name = input.nextLine().trim();

            // Check if user wants to stop
            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            // Append name if it's not empty
            if (!name.isEmpty()) {
                if (namesBuilder.length() > 0) {
                    namesBuilder.append(", ");
                }
                namesBuilder.append(name);
            }
        }

        // Final Greeting Logic
        String finalOutput = namesBuilder.length() > 0 
                             ? namesBuilder.toString() 
                             : "World";

        System.out.println("\nHello, " + finalOutput + "!");

        // Close the scanner resource
        input.close();
    }
}