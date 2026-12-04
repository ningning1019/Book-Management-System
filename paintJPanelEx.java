import javax.swing.*;
import java.awt.*;

public class paintJPanelEx extends JFrame {
    private MyPanel panel = new MyPanel();
    public paintJPanelEx() {
        setTitle("Example of paintComponent() in JPanel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panel);
        setSize(250,220);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        public void paintComponent(Graphics g) {
            super.paintComponent(g); // 必须调用，清空画布
            g.setColor(Color.BLUE);
            g.drawRect(10,10,50,50);  // 蓝色矩形 (x,y,宽,高)
            g.drawRect(50,50,50,50);
            g.setColor(Color.MAGENTA);
            g.drawRect(90,90,50,50); // 品红色矩形
        }
    }
    public static void main(String [] args) {
        new paintJPanelEx();
    }
}