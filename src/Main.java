import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame=new JFrame("PawPal");
            PawPal pawPal=new PawPal();
            frame.setContentPane(pawPal.getGlavni());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000,700);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.setTitle("PawPal Kartoteka");
            frame.setMinimumSize(new java.awt.Dimension(800, 500));
        });
    }
}