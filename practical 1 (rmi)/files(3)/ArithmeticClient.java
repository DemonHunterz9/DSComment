// Import RMI Naming class to look up remote objects in the RMI registry
import java.rmi.Naming;
// Import Scanner class for reading user input from the console
import java.util.Scanner;

/**
 * ArithmeticClient - RMI Client for the Arithmetic Service
 * This client connects to a remote ArithmeticService via Java RMI,
 * takes two numbers and an operation choice from the user,
 * and displays the result returned by the remote server.
 */
public class ArithmeticClient {

    /**
     * Main method - entry point of the RMI client application
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            // Look up the remote ArithmeticService object from the RMI registry running on localhost
            ArithmeticService arithmeticService =
                (ArithmeticService) Naming.lookup("rmi://localhost/ArithmeticService");

            // Create a Scanner object to read input from the standard input (keyboard)
            Scanner scanner = new Scanner(System.in);

            // Prompt the user to enter the first operand
            System.out.print("Enter the first number: ");
            double num1 = scanner.nextDouble();

            // Prompt the user to enter the second operand
            System.out.print("Enter the second number: ");
            double num2 = scanner.nextDouble();

            // Display the menu of available arithmetic operations
            System.out.println("\nChoose an operation:");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");

            // Prompt the user to select an operation by entering a number (1-4)
            System.out.print("Enter your choice (1-4): ");
            int choice = scanner.nextInt();

            // Variable to store the result returned from the remote service
            double result = 0;

            // Call the appropriate remote method based on the user's choice
            switch (choice) {
                case 1: result = arithmeticService.add(num1, num2); break;       // Remote add operation
                case 2: result = arithmeticService.subtract(num1, num2); break;  // Remote subtract operation
                case 3: result = arithmeticService.multiply(num1, num2); break;  // Remote multiply operation
                case 4: result = arithmeticService.divide(num1, num2); break;    // Remote divide operation
                default:
                    // Handle invalid menu choice
                    System.out.println("Invalid choice");
                    return;
            }

            // Display the result received from the remote ArithmeticService
            System.out.println("Result: " + result);

            // Close the scanner to release the input stream resource
            scanner.close();

        } catch (Exception e) {
            // Print the stack trace if any RMI or runtime exception occurs
            e.printStackTrace();
        }
    }
}
