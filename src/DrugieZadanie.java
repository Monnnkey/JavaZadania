import javax.swing.*;
import java.awt.*;

public class DrugieZadanie extends JFrame {
    public DrugieZadanie(){
        super("Hello World");
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        JPanel panel2 = new JPanel();

        panel2.setLayout(new GridLayout(2,6));
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel.add(new Button("Przycisk 1"));
        panel.add(new Button("Przycisk 2"));
        panel.add(new Button("Przycisk 3"));

        for(int i=0;i<10;i++){
            panel2.add(new Button("Button "+(i+1)));
        }

        add(panel,BorderLayout.NORTH);
        add(panel2,BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocation(50,50);
        setVisible(true);
    }

    public static void main() {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new DrugieZadanie();
            }
        });
    }
}
