/**
 * HelloApp.java - A Java application that greets multiple users passed via 
 * command-line arguments.
 *
 * This is the fourth step (UC4) in the HelloApp journey. This version 
 * extends the program's capability to handle an arbitrary number of names.
 * It iterates through the args array to join all provided names into a 
 * single comma-separated string. If no names are provided, it falls back
 * to the default "World".
 *
 * @author Veera Raghavan
 * @version 4.0
 */

/**
 * Key Java Concepts Used:
 * 1. Handling Arrays - Processing multiple values stored in the args array.
 * 2. String.join() - A convenient way to concatenate array elements with a delimiter.
 * 3. Conditional Assignment - Using logic to decide between user input and defaults.
 */

public class HelloApp {
    public static void main(String[] args) {
        String finalNames;

        // Step 1: Check if command-line arguments were provided
        if (args.length > 0) {
            // Step 2 & 3: Join all names in the array with a comma and a space
            finalNames = String.join(", ", args);
        } else {
            // Step 4: Use default value if the array is empty
            finalNames = "World";
        }

        // Step 5: Display the single greeting with all names
        System.out.println("Hello, " + finalNames + "!");
    }
}