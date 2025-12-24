
import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Scanner scan = new Scanner(System.in);

            System.out.println("Enter two numbers");

            int a= scan.nextInt();
            int b= scan.nextInt();

            // Stub
            Calculator calculator= (Calculator) Naming.lookup("rmi://localhost:2000/CalculatorService");
            System.out.println("Multiplication service called: "+ calculator.multiply(a, b));
        } catch (Exception e) {
        }
    }
}
