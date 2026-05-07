// Import the Remote interface to mark this as an RMI remote interface
import java.rmi.Remote;
// Import RemoteException which must be declared by all remote methods
import java.rmi.RemoteException;

/**
 * ArithmeticService - Remote Interface for the Arithmetic Service
 * This interface defines the contract for the remote arithmetic operations
 * that can be invoked by RMI clients over the network.
 * All methods declare RemoteException to handle RMI communication errors.
 */
public interface ArithmeticService extends Remote {

    /**
     * Adds two numbers remotely
     * @param a First operand
     * @param b Second operand
     * @return Sum of a and b
     * @throws RemoteException if a remote communication error occurs
     */
    double add(double a, double b) throws RemoteException;

    /**
     * Subtracts second number from the first remotely
     * @param a First operand
     * @param b Second operand
     * @return Difference of a and b
     * @throws RemoteException if a remote communication error occurs
     */
    double subtract(double a, double b) throws RemoteException;

    /**
     * Multiplies two numbers remotely
     * @param a First operand
     * @param b Second operand
     * @return Product of a and b
     * @throws RemoteException if a remote communication error occurs
     */
    double multiply(double a, double b) throws RemoteException;

    /**
     * Divides first number by the second remotely
     * @param a Dividend
     * @param b Divisor
     * @return Quotient of a divided by b
     * @throws RemoteException if a remote communication error occurs or division by zero is attempted
     */
    double divide(double a, double b) throws RemoteException;
}
