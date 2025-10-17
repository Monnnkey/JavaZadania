import java.awt.EventQueue;
import javax.swing.JFrame;

public class OsmeZadanie extends JFrame {
    public OsmeZadanie() {
        super("MouseTest");
        setSize(400,400);
        add(new MousePanel());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new OsmeZadanie();
            }
        });
    }
}
