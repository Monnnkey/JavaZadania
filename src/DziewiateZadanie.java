import javax.swing.*;
import java.awt.*;

public class DziewiateZadanie extends JFrame {
    public DziewiateZadanie(){
        super("Komponenty tekstowe");
        LoginListener listener = new LoginListener(this);
        JPanel loginPanel = new LoginPanel(listener);
        add(loginPanel);
        setPreferredSize(new Dimension(600, 400));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new DziewiateZadanie();
            }
        });
    }
}
