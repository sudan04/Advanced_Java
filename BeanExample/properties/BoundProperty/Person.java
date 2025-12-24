
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class Person {
    private String name;
    private PropertyChangeSupport support;

    public Person() {
    }


    publi@Override
public String toString() {
    return "Person [getName()=" + getName() + "]";
}
c Person() {
        support= new PropertyChangeSupport(this);
    }


    public void addPropertyChangeListener(PropertyChangeListener listener){
        support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener){
        support.removePropertyChangeListener(listener);
    }

    public void setName(String newName){
        String oldName= this.name;
        this.name= newName;
        support.firePropertyChange("name",oldName, newName);
    }


    public String getName() {
        return name;
    }


    public PropertyChangeSupport getSupport() {
        return support;
    }


    public void setSupport(PropertyChangeSupport support) {
        this.support = support;
    }
}
