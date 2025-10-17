import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ObrazPanel extends JPanel {
    private BufferedImage img;
    public ObrazPanel(){
        File imageFile = new File("java.png");
        try{
            img = ImageIO.read(imageFile);
        } catch (IOException e){
            System.err.println("Bład");
        }
        Dimension dimension = new Dimension(img.getWidth(),img.getHeight());
        setPreferredSize(dimension);
    }
    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(img, 0, 0, this);
    }
}
