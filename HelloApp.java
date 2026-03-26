/**
 * HelloApp.java - A Java application that displays a personalized greeting
 * using a command-line argument.
 *
 * This is the second step (UC2) in the HelloApp journey. The application 
 * enhances the static greeting from UC1 by accepting a user's name as a 
 * command-line argument. It reads the first element of the String array 
 * parameter (args[0]) and incorporates it into the output message.
 *
 * @author Veera Raghavan
 * @version 2.0
 */

/**
 * Key Java Concepts Used:
 * 1. Command-Line Arguments - Passing data to the program at startup.
 * 2. Array Indexing - Accessing the first element (args[0]) of the argument array.
 * 3. String Concatenation - Joining strings and variables using the '+' operator.
 */

public class HelloApp {
    public static void main(String[] args) {
        // Step 1: Read the name from the args[0] parameter
        String name = args[0];

        // Step 2: Display personalized greeting to the console
        System.out.println("Hello, " + name + "!");
    }
}