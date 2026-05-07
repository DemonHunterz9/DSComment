// Import RemoteException for handling RMI communication errors
import java.rmi.RemoteException;
// Import UnicastRemoteObject to export this object as a remote object over TCP
import java.rmi.server.UnicastRemoteObject;

/**
 * ArithmeticServiceImpl - Implementation of the ArithmeticService remote interface
 * This class extends UnicastRemoteObject to make it exportable as an RMI remote object,
 * and implements all four arithmetic operations defined in ArithmeticService.
 */
public class ArithmeticServiceImpl extends UnicastRemoteObject implements ArithmeticService {

    /**
     * Constructor - required to declare RemoteException since UnicastRemoteObject
     * constructor throws it during remote object export
     * @throws RemoteException if remote object export fails
     */
    public ArithmeticServiceImpl() throws RemoteException {
    }

    /**
     * Remotely adds two numbers
     * @param var1 First operand
     * @param var3 Second operand
     * @return Sum of var1 and var3
     * @throws RemoteException if a remote communication error occurs
     */
    public double add(double var1, double var3) throws RemoteException {
        return var1 + var3;
    }

    /**
     * Remotely subtracts second number from the first
     * @param var1 First operand
     * @param var3 Second operand
     * @return Difference of var1 and var3
     * @throws RemoteException if a remote communication error occurs
     */
    public double subtract(double var1, double var3) throws RemoteException {
        return var1 - var3;
    }

    /**
     * Remotely multiplies two numbers
     * @param var1 First operand
     * @param var3 Second operand
     * @return Product of var1 and var3
     * @throws RemoteException if a remote communication error occurs
     */
    public double multiply(double var1, double var3) throws RemoteException {
        return var1 * var3;
    }

    /**
     * Remotely divides first number by the second
     * Throws RemoteException if the divisor is zero to prevent division by zero
     * @param var1 Dividend
     * @param var3 Divisor
     * @return Quotient of var1 divided by var3
     * @throws RemoteException if division by zero is attempted or a communication error occurs
     */
    public double divide(double var1, double var3) throws RemoteException {
        if (var3 == 0.0) {
            // Throw RemoteException to signal that division by zero is not allowed
            throw new RemoteException("Cannot divide by zero");
        } else {
            // Perform and return the division result
            return var1 / var3;
        }
    }
}
