import java.beans.PropertyChangeListener;
import java.beans.PropertyVetoException;

public class VetoablePropertyChangeExample {
    public static void main(String[] args) throws Exception {
        BankAccount account = new BankAccount();

       account.addVetoableChangeListener(event -> {
            double newBalance = (Double) event.getNewValue();
            if (newBalance < 0) {
                throw new PropertyVetoException("Negative balance is not allowed!", event);
            }
            System.out.println("Veto Check Passed");
            
        });

        PropertyChangeListener propListener = event -> {
            System.out.println(
                "Balance Updated: " +
                "[Old: " + event.getOldValue() +
                ", New: " + event.getNewValue() + "]"
            );
        };

        account.addPropertyChangeListener(propListener);

        account.setBalance(500);


        try {
            account.setBalance(-200);
        } catch (PropertyVetoException e) {
            System.out.println("Veto Exception: " + e.getMessage());
        }
        account.setBalance(1500);
    }
}
