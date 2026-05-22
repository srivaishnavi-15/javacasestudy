import java.awt.*;
import java.awt.event.*;

public class DrawingApplication extends Frame implements MouseListener {

    int x, y;

    DrawingApplication() {

        setTitle("Drawing Application");

        setSize(500, 500);

        setVisible(true);

        addMouseListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public void paint(Graphics g) {

        g.setColor(Color.BLUE);
        g.fillRect(100, 100, 150, 100);

        g.setColor(Color.RED);
        g.fillOval(300, 100, 100, 100);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Java Drawing App", 150, 300);

        g.drawLine(50, 350, 400, 350);
    }

    public void mouseClicked(MouseEvent e) {
        Graphics g = getGraphics();

        g.setColor(Color.GREEN);
        g.fillOval(e.getX(), e.getY(), 30, 30);
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new DrawingApplication();
    }
}