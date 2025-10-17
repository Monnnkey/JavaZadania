import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class SzosteZadanie extends JFrame implements KeyListener {
    private int counter = 0;
    private String userInput = "";
    private final String secret = "dudek";

    static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SzosteZadanie();
            }
        });
    }

    public SzosteZadanie(){
        super("Klawiatura");
        setSize(300,100);
        addKeyListener(this);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        if(counter < secret.length()){
            checkSecret(c);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    private void checkSecret(char c){
        if(c == secret.charAt(counter)){
            counter++;
            userInput += c;
        } else {
            counter = 0;
            userInput = "";
        }
        if(userInput.equals(secret)){
            setTitle("Zgadles");
            System.out.println("Zgadles");
        }
    }
}
