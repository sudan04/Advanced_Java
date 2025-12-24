
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class FrameExample {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Basic Swing Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setSize(600, 500);

        JLabel nameLabel = new JLabel("Fullname:");
        nameLabel.setBounds(10, 20, 100, 20);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(10, 50, 100, 30);
        frame.add(nameField);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(10, 100, 100, 20);
        frame.add(phoneLabel);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(10, 130, 100, 30);
        frame.add(phoneField);

        JLabel mesLabel = new JLabel("Message:");
        mesLabel.setBounds(10, 190, 100, 30);
        frame.add(mesLabel);

        JTextArea mesArea = new JTextArea("");
        JScrollPane mScrollPane = new JScrollPane(mesArea);
        mScrollPane.setBounds(10, 220, 300, 50);
        frame.add(mScrollPane);

        JButton button = new JButton("Send message");
        button.setBounds(10, 290, 130, 30);
        frame.add(button);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(400, 20, 100, 20);
        frame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(400, 50, 150, 30);
        frame.add(emailField);

        JLabel courseLabel = new JLabel("Select Course:");
        courseLabel.setBounds(400, 100, 150, 20);
        frame.add(courseLabel);

        String[] courses = {"Select Course", "Java", "Python", "C++", "Web Development", "Database"};
        JComboBox<String> courseBox = new JComboBox<>(courses);
        courseBox.setBounds(400, 130, 150, 30);
        frame.add(courseBox);

        JTextArea dTextArea = new JTextArea("");
        JScrollPane dScrollPane = new JScrollPane(dTextArea);
        dScrollPane.setBounds(400, 220, 150, 50);
        frame.add(dScrollPane);
        

        StringBuilder sb= new StringBuilder();
        button.addActionListener((actionEvent) -> {
            sb.setLength(0);
            sb.append("1. Name "+ nameField.getText() +"\n");
            sb.append(phoneField.getText());
            sb.append(mesArea.getText());
            sb.append(emailField.getText());
            sb.append(courses[courseBox.getSelectedIndex()]);

            dTextArea.setText(sb.toString());
        });

        frame.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            }

            @Override
            public void mousePressed(MouseEvent e) {
                dTextArea.setText(e.getXOnScreen()+" , "+ e.getYOnScreen());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }
        });


        nameField.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                // dTextArea.setText(String.valueOf(e.getKeyCode()));
                // System.out.println(e.getKeyChar());
            }

            @Override
            public void keyPressed(KeyEvent e) {
                dTextArea.setText(String.valueOf(e.getKeyCode()));
                System.out.println(e.getKeyChar());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                
            }
        });

        frame.setVisible(true);
    }
}
