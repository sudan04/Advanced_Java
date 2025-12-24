
import java.awt.FlowLayout;

import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        JFrame frame= new JFrame("JavaBean Customizer Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 150);
        frame.setLayout(new FlowLayout());
        
        Person p= new Person();
        p.setName("Sudan");


        CustomizerExample cm= new CustomizerExample();
        cm.setObject(p);



        frame.add(cm);

        frame.setVisible(true);
    }
}
