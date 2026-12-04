# Java--Program
codecreators
import java.awt.*;
import javax.swing.*;

public class LoveHeart extends JPanel {

    double scale = 1.0;
    double change = 0.01;
    String name;

    LoveHeart(String name) {
        this.name = name;

        Timer timer = new Timer(20, e -> {
            scale += change;

            if (scale >= 1.2 || scale <= 0.8) {
                change = -change;
            }

            repaint();
        });

        timer.start();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int cx = getWidth() / 2;
        int cy = getHeight() / 2;

        g2.translate(cx, cy);
        g2.scale(scale, scale);

        int[] x = new int[1000];
        int[] y = new int[1000];

        for (int i = 0; i < 1000; i++) {

            double t = 2 * Math.PI * i / 1000;

            double hx = 16 * Math.pow(Math.sin(t), 3);

            double hy = 13 * Math.cos(t)
                    - 5 * Math.cos(2 * t)
                    - 2 * Math.cos(3 * t)
                    - Math.cos(4 * t);

            x[i] = (int)(hx * 10);
            y[i] = (int)(-hy * 10);
        }

        g2.setColor(Color.RED);
        g2.fillPolygon(x, y, 1000);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 22));

        String message = "I Love You";

        FontMetrics fm = g2.getFontMetrics();

        g2.drawString(
            message,
            -fm.stringWidth(message) / 2,
            0
        );

        g2.setFont(new Font("Arial", Font.BOLD, 20));

        fm = g2.getFontMetrics();

        g2.drawString(
            name,
            -fm.stringWidth(name) / 2,
            30
        );
    }

    public static void main(String[] args) {

        String name = JOptionPane.showInputDialog(
            "Enter your name:"
        );

        if (name == null || name.trim().isEmpty()) {
            name = "Someone Special";
        }

        JFrame frame = new JFrame("❤️ Love Animation ❤️");

        frame.add(new LoveHeart(name));

        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
