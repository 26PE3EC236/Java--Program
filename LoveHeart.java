import java.awt.*;
import javax.swing.*;

public class LoveHeart extends JPanel {

    private static final int POINT_COUNT = 1000;
    private static final int[] HEART_X = new int[POINT_COUNT];
    private static final int[] HEART_Y = new int[POINT_COUNT];
    private static final Font MESSAGE_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 22);
    private static final Font NAME_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 20);
    private static final String MESSAGE = "I Love You";

    static {
        for (int i = 0; i < POINT_COUNT; i++) {
            double t = 2 * Math.PI * i / POINT_COUNT;
            double sin = Math.sin(t);
            double cos = Math.cos(t);

            HEART_X[i] = (int) (16 * sin * sin * sin * 10);
            HEART_Y[i] = (int) -(13 * cos
                    - 5 * Math.cos(2 * t)
                    - 2 * Math.cos(3 * t)
                    - Math.cos(4 * t)) * 10;
        }
    }

    private double scale = 1.0;
    private double change = 0.01;
    private final String name;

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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.translate(getWidth() / 2.0, getHeight() / 2.0);
            g2.scale(scale, scale);

            g2.setColor(Color.RED);
            g2.fillPolygon(HEART_X, HEART_Y, POINT_COUNT);

            g2.setColor(Color.WHITE);
            g2.setFont(MESSAGE_FONT);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(MESSAGE, -fm.stringWidth(MESSAGE) / 2, 0);

            g2.setFont(NAME_FONT);
            fm = g2.getFontMetrics();
            g2.drawString(name, -fm.stringWidth(name) / 2, 30);
        } finally {
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String name = JOptionPane.showInputDialog("Enter your name:");
            if (name == null || name.trim().isEmpty()) {
                name = "Someone Special";
            } else {
                name = name.trim();
            }

            JFrame frame = new JFrame("Love Animation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 600);
            frame.setLocationRelativeTo(null);
            frame.add(new LoveHeart(name));
            frame.setVisible(true);
        });
    }
}
