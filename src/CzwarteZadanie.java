import javax.swing.*;
import java.awt.*;

public class CzwarteZadanie extends JFrame {
    public CzwarteZadanie(){
        super("Super fajny obrazek");
        JPanel panel = new ObrazPanel();
        add(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CzwarteZadanie();
            }
        });
    }
}
