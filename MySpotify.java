import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.*;

public class MySpotify extends JFrame {

    Color green = new Color(30, 215, 96);
    Color background = new Color(18, 18, 18);

    JLabel albumCover;

    MySpotify() {

        setTitle("My Spotify");
        setSize(1000, 700);
        setMinimumSize(new Dimension(600, 400));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(1, 2));

        // LEFT HALF - SPOTIFY LOGO

        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(background);

        SpotifyLogo logo = new SpotifyLogo();

        leftPanel.add(logo);

        // RIGHT HALF - ALBUM COVER

        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(background);

        // ALBUM COVER

        albumCover = new JLabel(
            "ADD ALBUM COVER",
            SwingConstants.CENTER
        );

        albumCover.setPreferredSize(new Dimension(250, 250));
        albumCover.setMinimumSize(new Dimension(100, 100));

        albumCover.setOpaque(true);
        albumCover.setBackground(new Color(40, 40, 40));
        albumCover.setForeground(green);

        albumCover.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        albumCover.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        // CLICK TO UPLOAD IMAGE

        albumCover.addMouseListener(
            new java.awt.event.MouseAdapter() {

                @Override
                public void mouseClicked(
                    java.awt.event.MouseEvent e
                ) {
                    chooseCover();
                }
            }
        );

        rightPanel.add(albumCover);

        // ADD PANELS

        add(leftPanel);
        add(rightPanel);

        // REPAINT WHEN WINDOW RESIZES

        addComponentListener(
            new java.awt.event.ComponentAdapter() {

                @Override
                public void componentResized(
                    java.awt.event.ComponentEvent e
                ) {
                    repaint();
                }
            }
        );

        setVisible(true);
    }

    // UPLOAD ALBUM COVER

    void chooseCover() {

        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this)
            == JFileChooser.APPROVE_OPTION) {

            try {

                BufferedImage image = ImageIO.read(
                    chooser.getSelectedFile()
                );

                if (image != null) {

                    Image scaled = image.getScaledInstance(
                        250, 250, Image.SCALE_SMOOTH
                    );

                    albumCover.setText("");

                    albumCover.setIcon(
                        new ImageIcon(scaled)
                    );
                }

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Unable to load image!"
                );
            }
        }
    }

    // LARGE RESPONSIVE SPOTIFY LOGO

    class SpotifyLogo extends JPanel {

        SpotifyLogo() {

            setOpaque(false);

            setPreferredSize(
                new Dimension(450, 450)
            );

            setMinimumSize(
                new Dimension(150, 150)
            );
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // LOGO SIZE

            int size = Math.min(
                getWidth(), getHeight()
            ) - 10;

            if (size <= 0) {

                g2.dispose();
                return;
            }

            // CENTER LOGO

            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;

            float scale = size / 350f;

            // GREEN CIRCLE

            g2.setColor(green);

            g2.fillOval(x, y, size, size);

            // SPOTIFY WAVES

            g2.setColor(background);

            g2.setStroke(new BasicStroke(
                23 * scale,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));

            g2.drawArc(
                x + (int)(65 * scale),
                y + (int)(85 * scale),
                (int)(220 * scale),
                (int)(130 * scale),
                15, 145
            );

            g2.setStroke(new BasicStroke(
                20 * scale,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));

            g2.drawArc(
                x + (int)(85 * scale),
                y + (int)(145 * scale),
                (int)(180 * scale),
                (int)(105 * scale),
                15, 145
            );

            g2.setStroke(new BasicStroke(
                17 * scale,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));

            g2.drawArc(
                x + (int)(105 * scale),
                y + (int)(205 * scale),
                (int)(140 * scale),
                (int)(75 * scale),
                15, 145
            );

            g2.dispose();
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MySpotify();
        });
    }
}
