
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class TextDecoration extends JPanel{ 
    public static void main(String[] args) {
        TextDecoration s = new TextDecoration();

        JFrame frame = new JFrame("TxtDec");

        frame.add(s);
        frame.setSize(500, 600);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    protected void paintComponent(Graphics g){
        Graphics2D gd= (Graphics2D) g;
        gd.setFont(new Font("poppins", Font.ITALIC, 24));
        gd.setColor(Color.BLUE);
        gd.drawString("Java is just a language", 100, 200);
    }
}