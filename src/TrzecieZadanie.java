import javax.swing.*;
import java.awt.*;

public class TrzecieZadanie extends JFrame {
    public TrzecieZadanie(){
        super("Rysowanie");
        JPanel panel = new MyPanel();

        add(panel);

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {

            @Override
            public void run() {
                new TrzecieZadanie();
            }
        });
    }
}
