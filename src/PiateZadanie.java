import javax.swing.*;
import java.awt.*;

public class PiateZadanie extends JFrame {
    public PiateZadanie(){
        super("Test akcji");
        JPanel panel = new ButtonPanel();
        add(panel);;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    static void main() {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PiateZadanie();
            }
        });
    }
}
