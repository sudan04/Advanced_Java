
import java.beans.PropertyChangeListener;

public class BoundPropertyChangeExample {
    public static void main(String[] args) {
        Person person = new Person();

        PropertyChangeListener listener= event ->{
            System.out.println(
                "Property Change: "+ event.getPropertyName()+
                "[Old: "+ event.getOldValue() +
                ", New: "+ event.getNewValue()+ "]"
            );
        };

        person.addPropertyChangeListener(listener);

        person.setName("Pervesh");

        person.setName("BOB");

        person.removePropertyChangeListener(listener);
        person.setName("Charlie");

        person.addPropertyChangeListener(listener);
        person.setName("Sudan");
    }
}
