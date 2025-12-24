import org.omg.CORBA.*;
import org.omg.CosNaming.*;

public class CalculatorClient {
    public static void main(String[] args) {
        try {

            // Step 1: Initialize the ORB (needed to talk to CORBA services)
            ORB orb = ORB.init(args, null);

            // Step 2: Get reference to Naming Service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");

            // Step 3: Narrow the generic reference to NamingContextExt
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Step 4: Look up the remote Calculator object by name
            Calculator calc = CalculatorHelper.narrow(
                ncRef.resolve_str("CalculatorService")
            );

            System.out.println("Client connected to CalculatorService");

            // Step 5: Invoke remote method
            long result = calc.multiply(5, 6);

            System.out.println("Result of 5 * 6 = " + result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
