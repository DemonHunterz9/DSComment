// Import generated CORBA stubs from the CalculatorApp module (produced by idlj compiler)
import CalculatorApp.*;
// Import core CORBA classes including ORB and base Object type
import org.omg.CORBA.*;
// Import CORBA Naming Service classes for resolving remote object references by name
import org.omg.CosNaming.*;

/**
 * CalculatorClient - CORBA Client for the Calculator Service
 * This client initializes the ORB, looks up the remote Calculator object
 * via the CORBA Naming Service, and invokes arithmetic operations on it.
 */
public class CalculatorClient {

    /**
     * Main method - entry point of the CORBA client application
     * @param args Command-line arguments passed to ORB initialization (e.g., -ORBInitialPort)
     */
    public static void main(String args[]) {
        try {
            // Initialize the ORB (Object Request Broker) using command-line arguments
            ORB orb = ORB.init(args, null);

            // Resolve the CORBA Naming Service initial reference from the ORB
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");

            // Narrow the generic object reference to a NamingContextExt for string-based lookup
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Look up the "Calculator" remote object by name and narrow it to the Calculator type
            Calculator calculator = CalculatorHelper.narrow(ncRef.resolve_str("Calculator"));

            // Invoke the remote add operation and print the result
            System.out.println("Addition (10 + 5): " + calculator.add(10, 5));

            // Invoke the remote subtract operation and print the result
            System.out.println("Subtraction (10 - 5): " + calculator.subtract(10, 5));

            // Invoke the remote multiply operation and print the result
            System.out.println("Multiplication (10 * 5): " + calculator.multiply(10, 5));

            try {
                // Invoke the remote divide operation with a valid divisor
                System.out.println("Division (10 / 2): " + calculator.divide(10, 2));

                // Invoke the remote divide operation with zero as divisor — expected to throw DivisionByZero
                System.out.println("Division (10 / 0): " + calculator.divide(10, 0));

            } catch (DivisionByZero e) {
                // Handle the custom CORBA DivisionByZero exception raised by the server
                System.out.println("Error: Division by zero is not allowed!");
            }

        } catch (Exception e) {
            // Print error message and stack trace for any CORBA or general exception
            System.err.println("Client exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
