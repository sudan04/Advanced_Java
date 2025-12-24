
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class BorderLayoutExample {

    public static void main(String[] args) {
        JFrame frame = new JFrame("FlowLayout Example");
        frame.setLayout(new BorderLayout());

        JButton button1 = new JButton("Right Sidebar");
        JButton button2 = new JButton("Left Sidebar");
        JButton button3 = new JButton("Header");
        JButton button4 = new JButton("Footer");
        JButton button5 = new JButton("Button 5");

        frame.add(button1, BorderLayout.EAST);
        frame.add(button2, BorderLayout.WEST);
        frame.add(button3,BorderLayout.NORTH);
        frame.add(button4,BorderLayout.SOUTH);
        frame.add(button5);

        frame.setTitle("No Layout Example");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
