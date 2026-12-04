import view.BookManageFrame;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new BookManageFrame().setVisible(true);
        });
    }
}