import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class Flames extends JFrame {

    private String result;
    private String name1;
    private String name2;

    private Color bgColor;
    private String emoji;
    private String message;

    private int heartPosition;
    private javax.swing.Timer animationTimer;

    public Flames() {
        this(null, null);
    }

    private Flames(String name1, String name2) {
        setTitle("FLAMES LOVE CALCULATOR");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        if (name1 == null) {
            name1 = JOptionPane.showInputDialog(this, "Enter First Name:");
        }
        if (name1 == null || name1.trim().isEmpty()) {
            dispose();
            return;
        }

        if (name2 == null) {
            name2 = JOptionPane.showInputDialog(this, "Enter Second Name:");
        }
        if (name2 == null || name2.trim().isEmpty()) {
            dispose();
            return;
        }

        this.name1 = name1.trim();
        this.name2 = name2.trim();

        result = calculateFlames(name1, name2);

        setupResult();
        getContentPane().add(new DrawingPanel());
        setVisible(true);

        animationTimer = new javax.swing.Timer(150, e -> {
            heartPosition += 5;
            if (heartPosition > getHeight()) {
                heartPosition = 0;
            }
            repaint();
        });
        animationTimer.start();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent event) {
                animationTimer.stop();
            }
        });
    }

    // FLAMES Calculation

    private String calculateFlames(String n1, String n2) {
        StringBuilder s1 = new StringBuilder();
        StringBuilder s2 = new StringBuilder();

        for (char c : n1.toLowerCase(Locale.ROOT).toCharArray()) {
            if (Character.isLetter(c)) {
                s1.append(c);
            }
        }
        for (char c : n2.toLowerCase(Locale.ROOT).toCharArray()) {
            if (Character.isLetter(c)) {
                s2.append(c);
            }
        }

        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            int matchIndex = s2.indexOf(String.valueOf(c));
            if (matchIndex >= 0) {
                s1.deleteCharAt(i);
                s2.deleteCharAt(matchIndex);
                i--;
            }
        }

        int count = s1.length() + s2.length();

        if (count == 0) {
            return "Friends";
        }

        StringBuilder flames = new StringBuilder("FLAMES");

        int index = 0;

        while (flames.length() > 1) {

            index = (index + count - 1) % flames.length();

            flames.deleteCharAt(index);
        }

        switch (flames.charAt(0)) {

            case 'F': return "Friends";
            case 'L': return "Love";
            case 'A': return "Affection";
            case 'M': return "Marriage";
            case 'E': return "Enemies";
            case 'S': return "Siblings";
        }

        return "";
    }

    // Result Setup

    void setupResult() {

        switch (result) {

            case "Friends":
                emoji = "F";
                message = "Best Friends Forever!";
                bgColor = new Color(135, 206, 250);
                break;

            case "Love":
                emoji = "\u2665";
                message = "Love is in the Air!";
                bgColor = new Color(255, 182, 193);
                break;

            case "Affection":
                emoji = "*";
                message = "Special Care and Affection!";
                bgColor = new Color(255, 218, 185);
                break;

            case "Marriage":
                emoji = "R";
                message = "A Beautiful Wedding!";
                bgColor = new Color(255, 215, 150);
                break;

            case "Enemies":
                emoji = "X";
                message = "Tom and Jerry Forever!";
                bgColor = new Color(255, 120, 120);
                break;

            case "Siblings":
                emoji = "S";
                message = "Partners in Crime!";
                bgColor = new Color(144, 238, 144);
                break;

            default:
                emoji = "*";
                message = "Keep Trying!";
                bgColor = Color.LIGHT_GRAY;
                break;
        }
    }

    // Animation and Graphics

    private class DrawingPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();

        // Background

        g2.setColor(bgColor);
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Names

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 24));

        String names = name1 + "  +  " + name2;

        g2.drawString(names, 150, 100);

        // Main Emoji

        g2.setFont(new Font("Serif", Font.PLAIN, 100));

        g2.drawString(emoji, 230, 240);

        // Result

        g2.setFont(new Font("Arial", Font.BOLD, 38));
        g2.drawString(result.toUpperCase(), 160, 320);

        // Message

        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString(message, 100, 370);

        // Floating Animation

        if (result.equals("Love")) {

            g2.setFont(new Font("Serif", Font.PLAIN, 35));

            for (int i = 0; i < 8; i++) {

                int x = (i * 80 + heartPosition) % width;

                int y = (i * 65 + heartPosition) % getHeight();

                g2.setColor(Color.RED);

                g2.drawString("\u2665", x, y);
            }
        }

        if (result.equals("Friends")) {

            g2.setFont(new Font("Serif", Font.PLAIN, 35));

            g2.setColor(Color.BLUE);

            g2.drawString("\u2605", heartPosition % width, 180);

            g2.drawString("\u2605",
                    (width - heartPosition % width), 400);
        }

        if (result.equals("Affection")) {

            g2.setFont(new Font("Serif", Font.PLAIN, 30));

            g2.setColor(Color.ORANGE);

            g2.drawString("\u2665", 50, heartPosition % getHeight());

            g2.drawString("\u2665", 500,
                    (getHeight() - heartPosition % getHeight()));
        }

        if (result.equals("Marriage")) {

            g2.setFont(new Font("Serif", Font.PLAIN, 35));

            g2.setColor(Color.ORANGE);

            g2.drawString("\u2726", 50, heartPosition % getHeight());

            g2.drawString("\u2726", 500,
                    (getHeight() - heartPosition % getHeight()));
        }

        if (result.equals("Enemies")) {

            g2.setFont(new Font("Serif", Font.PLAIN, 35));

            g2.setColor(Color.RED);

            g2.drawString("\u26A1", heartPosition % width, 180);

            g2.drawString("\u26A1",
                    width - heartPosition % width, 400);
        }

        if (result.equals("Siblings")) {

            g2.setFont(new Font("Serif", Font.PLAIN, 35));

            g2.setColor(Color.GREEN);

            g2.drawString("\u2605", heartPosition % width, 180);

            g2.drawString("\u2605",
                    width - heartPosition % width, 400);
        }
        g2.dispose();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Flames());
    }
}