import javax.swing.*;
import java.awt.*;

public class MultiplePanels extends JFrame {
    public MultiplePanels() {
        setTitle("Multiple Panels and ...");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());

        // North panel: light gray background with three buttons
        JPanel northPanel = new JPanel();
        northPanel.setBackground(Color.LIGHT_GRAY);
        northPanel.add(new JButton("Open"));
        northPanel.add(new JButton("Read"));
        northPanel.add(new JButton("Close"));
        contentPane.add(northPanel, BorderLayout.NORTH);

        // Center panel: labels placed at random positions (0 ~ less than 200)
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(null);
        String[] textArray = {"Hello", "Java", "Love"};

        for (String text : textArray) {
            JLabel label = new JLabel(text);
            int x = (int) (Math.random() * 200);
            int y = (int) (Math.random() * 200);
            label.setLocation(x, y);
            label.setSize(60, 20);
            centerPanel.add(label);
        }
        contentPane.add(centerPanel, BorderLayout.CENTER);

        setSize(300, 300);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MultiplePanels();
    }
}