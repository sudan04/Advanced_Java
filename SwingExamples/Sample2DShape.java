
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Sample2DShape extends JPanel {

    public static void main(String[] args) {
        Sample2DShape s = new Sample2DShape();

        JFrame frame = new JFrame("Shapes");

        frame.add(s);
        frame.setSize(500, 600);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        g2d.drawRect(50, 50, 200, 100);
        g2d.setColor(Color.RED);

        g2d.fillRect(50, 50, 200, 100);

        g2d.drawRect(200, 200, 200, 200);

        g2d.setColor(Color.YELLOW);
        g2d.fillRect(200, 200, 200, 200);
    }
}
