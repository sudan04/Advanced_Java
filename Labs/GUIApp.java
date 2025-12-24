import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class GUIApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GUI Example");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 1));
        JLabel label = new JLabel("Enter your name:");
        JTextField field = new JTextField();
        JButton button = new JButton("Click");

        panel.add(label);
        panel.add(field);
        panel.add(button);

        frame.add(panel);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = field.getText();
                JOptionPane.showMessageDialog(frame, "Hello " + name + "!");
            }
        });


        frame.setVisible(true);
    }
}
