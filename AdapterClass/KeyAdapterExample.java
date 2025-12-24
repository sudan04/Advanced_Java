import java.awt.TextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class KeyAdapterExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("KeyAdapter Example");
        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Name:");
        label.setBounds(50, 50, 100, 30); 
        frame.add(label);

        TextField textField = new TextField();
        textField.setBounds(150, 50, 200, 30);
        frame.add(textField);

        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e){
                char ch= e.getKeyChar();
                System.out.println(ch);
            }
        });


        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e){
                System.out.println("X: "+ e.getXOnScreen()+" Y: "+ e.getYOnScreen());
            }
        });

        frame.setVisible(true);
    }
}
