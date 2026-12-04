import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class JComponentEx extends JFrame {
    public JComponentEx() {
        super("Example of Common JComponent Methods");
        Container contentPane = getContentPane();
        contentPane.setLayout(new FlowLayout());

        JButton b1 = new JButton("Magenta/Yellow Button");
        JButton b2 = new JButton("Disabled Button");
        JButton b3 = new JButton("getX(), getY()");

        b1.setBackground(Color.YELLOW);
        b1.setForeground(Color.MAGENTA);
        b1.setFont(new Font("Arial", Font.ITALIC, 20));

        b2.setEnabled(false);

        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton sourceButton = (JButton) e.getSource();
                JComponentEx frame = (JComponentEx) sourceButton.getTopLevelAncestor();
                frame.setTitle(sourceButton.getX() + "," + sourceButton.getY());
            }
        });

        contentPane.add(b1);
        contentPane.add(b2);
        contentPane.add(b3);

        setSize(260, 200);
        setVisible(true);
    }

    public static void main(String[] args) {
        new JComponentEx();
    }
}