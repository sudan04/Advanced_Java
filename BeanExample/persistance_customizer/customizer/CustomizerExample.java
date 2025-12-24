
import java.awt.FlowLayout;
import java.beans.Customizer;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class CustomizerExample extends JPanel implements Customizer{

    private Person person;

    private JTextField name = new JTextField();
    private PropertyChangeSupport support= new PropertyChangeSupport(this);


    public CustomizerExample() {
        setLayout(new FlowLayout());
        add(new JLabel("Set name: "));
        add(name);  

        name.addActionListener(event-> {
            if(person != null){
                String newName= name.getText();
                System.out.println(newName);
                person.setName(newName);
                support.firePropertyChange("name", null, newName);
            }
        });
    }

    @Override
    public void setObject(Object bean) {
        this.person= (Person) bean;
        name.setText(this.person.getName());
    }

    @Override
    public void addPropertyChangeListener(PropertyChangeListener listener){
        support.addPropertyChangeListener(listener);
    }

    @Override
    public void removePropertyChangeListener(PropertyChangeListener listener){
        support.removePropertyChangeListener(listener);
    }
}
