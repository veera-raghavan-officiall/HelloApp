/**
 * HelloApp.java - A robust Java application that displays a personalized greeting
 * or a default message if no input is provided.
 *
 * This is the third step (UC3) in the HelloApp journey. This version addresses
 * the fragility of UC2 by implementing a check for command-line arguments. 
 * If the user provides a name, it is used; otherwise, the program defaults 
 * to "World" to prevent an ArrayIndexOutOfBoundsException.
 *
 * @author Veera Raghavan
 * @version 3.0
 */

/**
 * Key Java Concepts Used:
 * 1. Array Length Property - Using args.length to determine the number of arguments.
 * 2. Conditional Logic (if-else) - Choosing between two paths of execution.
 * 3. Default Values - Providing a fallback to ensure the app remains user-friendly.
 */

public class HelloApp {
    public static void main(String[] args) {
        String name;

        // Step 1: Check if a command-line argument was provided
        if (args.length > 0) {
            // Step 2: If argument exists, read name from args[0]
            name = args[0];
        } else {
            // Step 3: If no argument, use the default value "World"
            name = "World";
        }

        // Step 4: Display the personalized greeting
        System.out.println("Hello, " + name + "!");
    }
}