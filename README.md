import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class CareerMatcher extends JFrame {

    private static final String[] CAREERS = {
        "Software Development",
        "Data Science and AI",
        "UI/UX Design",
        "Electronics Engineering",
        "Business and Management"
    };

    private static final String[] DESCRIPTIONS = {
        "Build applications, websites, and software solutions.",
        "Discover insights from data and develop intelligent systems.",
        "Create attractive, easy-to-use digital experiences.",
        "Design circuits and work with modern electronic devices.",
        "Lead projects, organizations, and new business ideas."
    };

    private static final String[] SKILLS = {
        "Java, Python, C, Problem Solving",
        "Python, Statistics, Mathematics, AI",
        "Figma, HTML, CSS, Creativity",
        "Circuit Design, C, Electronics",
        "Communication, Leadership, Marketing"
    };

    private static final Color[] COLORS = {
        new Color(88, 166, 255),
        new Color(155, 114, 207),
        new Color(255, 126, 150),
        new Color(72, 187, 120),
        new Color(255, 180, 82)
    };

    private final String name;
    private final int[] scores;
    private final int[] ranking;
    private boolean completed;
    private int particlePosition;
    private Timer animationTimer;

    public CareerMatcher() {
        setTitle("Career Interest Matcher");
        setSize(760, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        String enteredName = JOptionPane.showInputDialog(
            this,
            "Enter your name:",
            "Career Interest Matcher",
            JOptionPane.PLAIN_MESSAGE
        );

        if (enteredName == null || enteredName.trim().isEmpty()) {
            dispose();
            name = "";
            scores = new int[CAREERS.length];
            ranking = createRanking();
            return;
        }

        name = enteredName.trim();
        scores = askQuestions();
        ranking = createRanking();
        if (!isDisplayable()) {
            return;
        }

        sortByScore(ranking, scores);
        add(new ResultPanel());
        completed = true;

        animationTimer = new Timer(40, event -> {
            particlePosition = (particlePosition + 3) % 760;
            repaint();
        });
        animationTimer.start();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent event) {
                if (animationTimer != null) {
                    animationTimer.stop();
                }
            }
        });
    }

    private int[] askQuestions() {
        int[] answers = new int[CAREERS.length];
        String[] questions = {
            "What do you enjoy doing?",
            "Which activity interests you most?",
            "What would you prefer to create?",
            "Which subject attracts you?",
            "What kind of work do you prefer?"
        };

        String[][] options = {
            { "Solving programming problems", "Analyzing information", "Designing creative things",
              "Working with circuits", "Managing people and ideas" },
            { "Building applications", "Finding patterns in data", "Creating attractive designs",
              "Building electronic devices", "Organizing projects" },
            { "A software application", "An intelligent AI system", "A website design",
              "An electronic device", "A business or startup" },
            { "Computer Science", "Mathematics", "Arts and Creativity",
              "Physics and Electronics", "Economics and Management" },
            { "Technical problem solving", "Research and analysis", "Creative designing",
              "Practical experiments", "Leadership and teamwork" }
        };

        for (int i = 0; i < questions.length; i++) {
            Object[] choiceLabels = new Object[options[i].length];
            for (int j = 0; j < options[i].length; j++) {
                choiceLabels[j] = (j + 1) + ". " + options[i][j];
            }

            Object choice = JOptionPane.showInputDialog(
                this,
                questions[i],
                "Question " + (i + 1) + " of " + questions.length,
                JOptionPane.QUESTION_MESSAGE,
                null,
                choiceLabels,
                choiceLabels[0]
            );

            if (choice == null) {
                dispose();
                return answers;
            }

            for (int j = 0; j < choiceLabels.length; j++) {
                if (choiceLabels[j].equals(choice)) {
                    answers[j]++;
                    break;
                }
            }
        }
        return answers;
    }

    private int[] createRanking() {
        int[] result = new int[CAREERS.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = i;
        }
        return result;
    }

    private void sortByScore(int[] order, int[] scoreValues) {
        for (int i = 0; i < order.length - 1; i++) {
            for (int j = i + 1; j < order.length; j++) {
                if (scoreValues[order[j]] > scoreValues[order[i]]) {
                    int temp = order[i];
                    order[i] = order[j];
                    order[j] = temp;
                }
            }
        }
    }

    private class ResultPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

            int best = ranking[0];
            Color accent = COLORS[best];

            g2.setColor(new Color(18, 24, 38));
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.setColor(accent);
            g2.fillRoundRect(24, 24, getWidth() - 48, 552, 28, 28);

            g2.setColor(new Color(255, 255, 255, 28));
            g2.fillOval(520, -70, 260, 260);
            g2.fillOval(-110, 390, 220, 220);

            g2.setColor(accent.darker());
            g2.fillRoundRect(44, 44, getWidth() - 88, 512, 22, 22);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            g2.drawString("CAREER INTEREST REPORT", 74, 82);

            g2.setFont(new Font("SansSerif", Font.PLAIN, 16));
            g2.setColor(new Color(220, 230, 245));
            g2.drawString("Prepared for " + name, 74, 108);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 34));
            drawCentered(g2, CAREERS[best], 278);

            g2.setFont(new Font("SansSerif", Font.PLAIN, 16));
            g2.setColor(new Color(225, 235, 248));
            drawCentered(g2, DESCRIPTIONS[best], 312);

            int percent = scores[best] * 100 / 5;
            g2.setFont(new Font("SansSerif", Font.BOLD, 20));
            g2.setColor(Color.WHITE);
            drawCentered(g2, "Top match: " + percent + "%", 358);

            g2.setFont(new Font("SansSerif", Font.BOLD, 14));
            g2.setColor(new Color(205, 218, 235));
            g2.drawString("Recommended skills", 74, 402);

            g2.setFont(new Font("SansSerif", Font.BOLD, 15));
            g2.setColor(Color.WHITE);
            g2.drawString(SKILLS[best], 74, 428);

            g2.setFont(new Font("SansSerif", Font.BOLD, 14));
            g2.setColor(new Color(205, 218, 235));
            g2.drawString("TOP 3 CAREER MATCHES", 74, 474);

            for (int i = 0; i < 3; i++) {
                int careerIndex = ranking[i];
                int y = 500 + i * 26;
                int match = scores[careerIndex] * 100 / 5;

                g2.setFont(new Font("SansSerif", Font.BOLD, 13));
                g2.setColor(Color.WHITE);
                g2.drawString((i + 1) + ". " + CAREERS[careerIndex], 74, y);

                g2.setColor(new Color(255, 255, 255, 90));
                g2.fillRoundRect(430, y - 12, 180, 10, 8, 8);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(430, y - 12, 180 * match / 100, 10, 8, 8);

                g2.setFont(new Font("SansSerif", Font.BOLD, 12));
                g2.drawString(match + "%", 624, y);
            }

            g2.setColor(new Color(255, 255, 255, 180));
            g2.setStroke(new BasicStroke(2));
            int x = (particlePosition * 2) % getWidth();
            g2.drawOval(x, 200 + (particlePosition / 12) % 180, 8, 8);

            g2.dispose();
        }

        private void drawCentered(Graphics2D g2, String text, int y) {
            FontMetrics metrics = g2.getFontMetrics();
            int x = (getWidth() - metrics.stringWidth(text)) / 2;
            g2.drawString(text, x, y);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CareerMatcher matcher = new CareerMatcher();
            if (matcher.completed) {
                matcher.setVisible(true);
            }
        });
    }
}
