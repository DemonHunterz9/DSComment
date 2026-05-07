// Import generated CORBA stubs from the CalculatorApp module (produced by idlj compiler)
import CalculatorApp.*;
// Import core CORBA classes including ORB and base Object type
import org.omg.CORBA.*;
// Import CORBA Naming Service classes for registering remote objects by name
import org.omg.CosNaming.*;
// Import Portable Object Adapter (POA) classes for managing servant lifecycle
import org.omg.PortableServer.*;

/**
 * CalculatorImpl - Server-side implementation of the Calculator CORBA interface
 * Extends CalculatorPOA (generated skeleton) and provides the actual
 * arithmetic logic that will be executed when remote clients invoke operations.
 */
class CalculatorImpl extends CalculatorPOA {

    // Reference to the ORB instance, stored for potential server-side ORB operations
    private ORB orb;

    /**
     * Setter to inject the ORB reference into this servant
     * @param orb_val The ORB instance initialized by the server
     */
    public void setORB(ORB orb_val) {
        orb = orb_val;
    }

    /**
     * Adds two floating-point numbers
     * @param a First operand
     * @param b Second operand
     * @return Sum of a and b
     */
    public float add(float a, float b) {
        return a + b;
    }

    /**
     * Subtracts second number from the first
     * @param a First operand
     * @param b Second operand
     * @return Difference of a and b
     */
    public float subtract(float a, float b) {
        return a - b;
    }

    /**
     * Multiplies two floating-point numbers
     * @param a First operand
     * @param b Second operand
     * @return Product of a and b
     */
    public float multiply(float a, float b) {
        return a * b;
    }

    /**
     * Divides first number by the second
     * Throws DivisionByZero if the divisor is zero
     * @param a Dividend
     * @param b Divisor
     * @return Quotient of a divided by b
     * @throws DivisionByZero if b is zero
     */
    public float divide(float a, float b) throws DivisionByZero {
        // Check for division by zero and raise the CORBA user exception
        if (b == 0) throw new DivisionByZero();
        return a / b;
    }
}

/**
 * CalculatorServer - CORBA Server for the Calculator Service
 * This class initializes the ORB, activates the POA, registers the
 * CalculatorImpl servant, binds it to the Naming Service, and starts
 * listening for incoming client requests.
 */
public class CalculatorServer {

    /**
     * Main method - entry point of the CORBA server application
     * @param args Command-line arguments passed to ORB initialization (e.g., -ORBInitialPort)
     */
    public static void main(String args[]) {
        try {
            // Initialize the ORB using command-line arguments
            ORB orb = ORB.init(args, null);

            // Obtain a reference to the Root POA from the ORB
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));

            // Activate the POA Manager to start accepting and processing requests
            rootpoa.the_POAManager().activate();

            // Create an instance of the Calculator servant implementation
            CalculatorImpl calculator = new CalculatorImpl();

            // Inject the ORB reference into the servant
            calculator.setORB(orb);

            // Convert the servant object to a CORBA object reference via the POA
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(calculator);

            // Narrow the generic CORBA object reference to the Calculator type
            Calculator href = CalculatorHelper.narrow(ref);

            // Resolve the CORBA Naming Service from the ORB
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");

            // Narrow the Naming Service reference to NamingContextExt for extended operations
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Create a name path for binding the Calculator object in the Naming Service
            NameComponent path[] = ncRef.to_name("Calculator");

            // Bind (or rebind) the Calculator object reference to the name "Calculator" in the registry
            ncRef.rebind(path, href);

            // Notify that the server is up and ready to handle client requests
            System.out.println("Calculator Server is running...");

            // Block and wait for incoming client requests indefinitely
            orb.run();

        } catch (Exception e) {
            // Print error message and stack trace for any CORBA or general exception
            System.err.println("Server exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
