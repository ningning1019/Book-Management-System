import javax.swing.*;
import java.awt.*;

public class GraphicsDrawLineEx extends JFrame {
    private MyPanel panel = new MyPanel();
    public GraphicsDrawLineEx() {
        setTitle("drawLine usage example");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panel);
        setSize(200, 170);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.RED); // 设置画笔红色
            g.drawLine(20, 20, 100, 100); // 画线：起点(20,20) → 终点(100,100)
        }
    }
    public static void main(String [] args) {
        new GraphicsDrawLineEx();
    }
}