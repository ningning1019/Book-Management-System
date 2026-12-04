import javax.swing.*;
import java.awt.*;

public class TextFieldEx extends JFrame {
    public TextFieldEx() {
        setTitle("Example of Creating Text Fields");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        c.setLayout(new FlowLayout());

        c.add(new JLabel("Name "));
        c.add(new JTextField(20));
        c.add(new JLabel("Department "));
        c.add(new JTextField("Computer Engineering ", 20));
        c.add(new JLabel("Address "));
        c.add(new JTextField("Seoul ...", 20));

        setSize(300, 150);
        setVisible(true);
    }
    public static void main(String[] args) {
        new TextFieldEx();
    }
}