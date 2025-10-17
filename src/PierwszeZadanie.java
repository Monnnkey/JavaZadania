import javax.swing.*;
import java.awt.*;

public class PierwszeZadanie extends JFrame {
    public PierwszeZadanie(){
        super("Hello World");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,200);
        setResizable(false);
        setVisible(true);
    }
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PierwszeZadanie();
            }
        });
    }
}