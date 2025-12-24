
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;

public class BankAccount {
    private double balance;
    private PropertyChangeSupport support;
    private VetoableChangeSupport vSupport;

    public BankAccount(){
        support= new PropertyChangeSupport(this);
        vSupport= new VetoableChangeSupport(this);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener){
        support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener){
        support.removePropertyChangeListener(listener);
    }

    public void addVetoableChangeListener(VetoableChangeListener listener){
        vSupport.addVetoableChangeListener(listener);
    }

    public void setBalance(double newBalance) throws Exception{
        double oldBalance= this.balance;

        // reject the negative balance 
        vSupport.fireVetoableChange("balance", oldBalance, newBalance);

        this.balance= newBalance;
        support.firePropertyChange("balance", oldBalance, newBalance);
    }
}
