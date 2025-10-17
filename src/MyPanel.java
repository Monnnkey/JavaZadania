import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class MyPanel extends JPanel {
    public MyPanel(){
        setPreferredSize(new Dimension(400,400));
    }

    @Override
    protected  void paintComponent(Graphics g){
        super.paintComponents(g);
        Graphics2D g2d = (Graphics2D) g;
        Rectangle2D rectangle = new Rectangle2D.Double(10,10,300,300);
        Ellipse2D ellipse2D = new Ellipse2D.Double(10,10,300,300);
        g2d.draw(rectangle);
        g2d.draw(ellipse2D);
    }
}
