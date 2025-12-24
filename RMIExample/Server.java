
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            // start the EMI Registry in port 2000
            LocateRegistry.createRegistry(2000);

            // create object
            Calculator calculator= new CalculatorImpl();

            // Bind registry (transportation layer)
            Naming.bind("rmi://localhost:2000/CalculatorService", calculator);

            System.out.println("Server is ready");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
