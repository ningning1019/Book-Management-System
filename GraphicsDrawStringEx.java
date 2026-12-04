import javax.swing.*;
import java.awt.*;

public class GraphicsDrawStringEx extends JFrame {
    private MyPanel panel = new MyPanel();
    public GraphicsDrawStringEx() {
        setTitle("drawString usage example");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panel);
        setSize(250,200);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawString("Java is fun.~~", 30,30);
            g.drawString("How much? As much as the sky and the earth!!!!", 60, 60);
        }
    }
    public static void main(String [] args) {
        new GraphicsDrawStringEx();
    }
}