
import java.rmi.Remote;
import java.rmi.RemoteException;

// step 1: Remote method
public interface Calculator extends Remote{
    int multiply(int a, int b) throws RemoteException;
}

