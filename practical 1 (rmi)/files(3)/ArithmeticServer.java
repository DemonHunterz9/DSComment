// Import RMI Naming class to bind remote objects to the RMI registry
import java.rmi.Naming;
// Import LocateRegistry to programmatically create the RMI registry
import java.rmi.registry.LocateRegistry;

/**
 * ArithmeticServer - RMI Server for the Arithmetic Service
 * This class starts the RMI registry, creates an instance of the
 * ArithmeticServiceImpl, and binds it to the registry so that
 * remote clients can look it up and invoke operations.
 */
public class ArithmeticServer {

    /**
     * Main method - entry point of the RMI server application
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            // Create and start the RMI registry on the default port 1099
            LocateRegistry.createRegistry(1099);

            // Create an instance of the remote service implementation
            ArithmeticServiceImpl arithmeticService = new ArithmeticServiceImpl();

            // Bind the remote service object to the RMI registry under the name "ArithmeticService"
            Naming.rebind("rmi://localhost/ArithmeticService", arithmeticService);

            // Notify that the server has started successfully and is ready to accept client requests
            System.out.println("Arithmetic Server is ready...");

        } catch (Exception e) {
            // Print the stack trace if any RMI or runtime exception occurs during startup
            e.printStackTrace();
        }
    }
}
