import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ClickLabelC extends JFrame {
    public ClickLabelC() {
        setTitle("Click Practice");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container contentPane = getContentPane();
        contentPane.setLayout(null);

        JLabel labelC = new JLabel("C");
        labelC.setSize(30, 30);
        labelC.setLocation(100, 100);

        labelC.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = (int)(Math.random() * 250);
                int y = (int)(Math.random() * 250);
                labelC.setLocation(x, y);
            }
        });

        contentPane.add(labelC);
        setSize(300, 300);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ClickLabelC();
    }
}