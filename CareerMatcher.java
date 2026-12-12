import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GradientPaint;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.ItemEvent;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class CareerMatcher extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final String[] CAREERS = {
        "Software Development",
        "Data Science and AI",
        "UI/UX Design",
        "Electronics Engineering",
        "Business and Management"
    };

    private static final String[] DESCRIPTIONS = {
        "Build applications and software solutions.",
        "Discover insights and develop intelligent systems.",
        "Create attractive, easy-to-use digital experiences.",
        "Design circuits and electronic devices.",
        "Lead projects and new business ideas."
    };

    private static final String[] SKILLS = {
        "Java, Python, C, Problem Solving",
        "Python, Statistics, Mathematics, AI",
        "Figma, HTML, CSS, Creativity",
        "Circuit Design, C, Electronics",
        "Communication, Leadership, Marketing"
    };

    private static final String[] QUESTIONS = {
        "What do you enjoy doing?",
        "Which activity interests you most?",
        "What would you prefer to create?",
        "Which subject attracts you?",
        "What kind of work do you prefer?"
    };

    private static final String[][] OPTIONS = {
        {
            "Solving programming problems", "Analyzing information",
            "Designing creative things", "Working with circuits",
            "Managing people and ideas"
        },
        {
            "Building applications", "Finding patterns in data",
            "Creating attractive designs", "Building electronic devices",
            "Organizing projects"
        },
        {
            "A software application", "An intelligent AI system",
            "A website design", "An electronic device", "A business or startup"
        },
        {
            "Computer Science", "Mathematics", "Arts and Creativity",
            "Physics and Electronics", "Economics and Management"
        },
        {
            "Technical problem solving", "Research and analysis",
            "Creative designing", "Practical experiments",
            "Leadership and teamwork"
        }
    };

    private String name;
    private final int[] scores = new int[CAREERS.length];
    private final int[] ranking = { 0, 1, 2, 3, 4 };
    private final int[] answers = { -1, -1, -1, -1, -1 };
    private final JTextField nameField = new JTextField(22);
    private int questionIndex;
    private String career;
    private String description;
    private String skills;
    private String message;

    private CareerMatcher() {
        setTitle("Career Interest Matcher");
        setSize(650, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showQuestion();
        setVisible(true);
    }

    private void showQuestion() {
        JPanel page = new JPanel(new java.awt.BorderLayout(12, 12));
        page.setBackground(new Color(255, 239, 245));
        page.setBorder(BorderFactory.createEmptyBorder(24, 35, 24, 35));

        JLabel title = new JLabel("CAREER INTEREST MATCHER", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(195, 32, 82));
        page.add(title, java.awt.BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setBackground(Color.WHITE);
        content.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(245, 180, 200), 2),
            BorderFactory.createEmptyBorder(20, 24, 20, 24)
        ));
        content.setLayout(new javax.swing.BoxLayout(content, javax.swing.BoxLayout.Y_AXIS));

        JLabel progress = new JLabel(
            "QUESTION " + (questionIndex + 1) + " OF " + QUESTIONS.length
        );
        progress.setAlignmentX(CENTER_ALIGNMENT);
        progress.setFont(new Font("Arial", Font.BOLD, 14));
        progress.setForeground(new Color(195, 32, 82));
        content.add(progress);
        content.add(javax.swing.Box.createVerticalStrut(12));

        if (questionIndex == 0) {
            JLabel nameLabel = new JLabel("Enter your name:");
            nameLabel.setAlignmentX(CENTER_ALIGNMENT);
            nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
            content.add(nameLabel);
            nameField.setMaximumSize(new Dimension(400, 36));
            nameField.setFont(new Font("Arial", Font.PLAIN, 16));
            nameField.setAlignmentX(CENTER_ALIGNMENT);
            content.add(nameField);
            content.add(javax.swing.Box.createVerticalStrut(14));
        }

        JLabel question = new JLabel(QUESTIONS[questionIndex]);
        question.setAlignmentX(CENTER_ALIGNMENT);
        question.setFont(new Font("Arial", Font.BOLD, 20));
        content.add(question);
        content.add(javax.swing.Box.createVerticalStrut(16));

        JPanel optionsPanel = new JPanel(new GridLayout(0, 1, 6, 6));
        optionsPanel.setBackground(Color.WHITE);
        ButtonGroup group = new ButtonGroup();
        JRadioButton[] choices = new JRadioButton[OPTIONS[questionIndex].length];
        for (int i = 0; i < choices.length; i++) {
            final int choiceIndex = i;
            JRadioButton choice = new JRadioButton(OPTIONS[questionIndex][i]);
            choice.setBackground(Color.WHITE);
            choice.setFont(new Font("Arial", Font.PLAIN, 16));
            choice.addItemListener(event -> {
                if (event.getStateChange() == ItemEvent.SELECTED) {
                    answers[questionIndex] = choiceIndex;
                }
            });
            group.add(choice);
            choices[i] = choice;
            optionsPanel.add(choice);
        }
        if (answers[questionIndex] >= 0) {
            choices[answers[questionIndex]].setSelected(true);
        }
        content.add(optionsPanel);
        content.add(javax.swing.Box.createVerticalGlue());

        JPanel navigation = new JPanel();
        navigation.setBackground(Color.WHITE);
        if (questionIndex > 0) {
            JButton previous = new JButton("Previous");
            previous.addActionListener(event -> {
                questionIndex--;
                showQuestion();
            });
            navigation.add(previous);
        }
        JButton next = new JButton(
            questionIndex == QUESTIONS.length - 1 ? "Show results" : "Next"
        );
        next.setBackground(new Color(195, 32, 82));
        next.setForeground(Color.WHITE);
        next.setFocusPainted(false);
        next.addActionListener(event -> advance());
        navigation.add(next);
        content.add(navigation);

        page.add(content, java.awt.BorderLayout.CENTER);
        setContentPane(page);
        revalidate();
        repaint();
    }

    private void advance() {
        if (questionIndex == 0) {
            name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please enter your name.", "Name required",
                    JOptionPane.INFORMATION_MESSAGE
                );
                nameField.requestFocusInWindow();
                return;
            }
        }
        if (answers[questionIndex] < 0) {
            JOptionPane.showMessageDialog(
                this, "Please select an answer to continue.", "Answer required",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if (questionIndex < QUESTIONS.length - 1) {
            questionIndex++;
            showQuestion();
        } else {
            showResults();
        }
    }

    private void showResults() {
        Arrays.fill(scores, 0);
        for (int answer : answers) {
            scores[answer]++;
        }
        sortByScore(ranking, scores);
        setupResult();

        setTitle("Your Career Match");
        setSize(700, 700);
        setContentPane(new DrawingPanel());
        setLocationRelativeTo(null);
        revalidate();
        repaint();
    }

    private void setupResult() {
        int best = ranking[0];
        career = CAREERS[best];
        description = DESCRIPTIONS[best];
        skills = SKILLS[best];

        switch (best) {
            case 0:
                message = "Create powerful software solutions!";
                break;
            case 1:
                message = "Turn data into intelligent decisions!";
                break;
            case 2:
                message = "Design beautiful digital experiences!";
                break;
            case 3:
                message = "Build and innovate with electronics!";
                break;
            default:
                message = "Lead teams and build your future!";
        }
    }

    private class DrawingPanel extends JPanel {
        private static final long serialVersionUID = 1L;

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int width = getWidth();
            int height = getHeight();
            if (width <= 0 || height <= 0) {
                g2.dispose();
                return;
            }

            g2.setPaint(new GradientPaint(
                0, 0, new Color(239, 246, 255),
                width, height, new Color(235, 235, 250)
            ));
            g2.fillRect(0, 0, width, height);

            g2.setColor(new Color(35, 54, 80));
            g2.setFont(new Font("Arial", Font.BOLD, 27));
            drawCentered(g2, "YOUR CAREER REPORT", 62);
            g2.setFont(new Font("Arial", Font.PLAIN, 19));
            drawCentered(g2, "Name: " + name, 112);
            g2.setColor(new Color(55, 93, 150));
            g2.setFont(new Font("Arial", Font.BOLD, 17));
            drawCentered(g2, "TOP CAREER MATCH", 180);
            g2.setColor(new Color(35, 54, 80));
            g2.setFont(new Font("Arial", Font.BOLD, 26));
            drawCentered(g2, career, 220);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            drawCentered(g2, message, 260);
            g2.setFont(new Font("Arial", Font.PLAIN, 15));
            drawCentered(g2, description, 296);
            int percent = scores[ranking[0]] * 100 / 5;
            g2.setFont(new Font("Arial", Font.BOLD, 17));
            drawCentered(g2, "Match Strength: " + percent + "%", 334);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            drawCentered(g2, "Recommended Skills", 382);
            g2.setFont(new Font("Arial", Font.PLAIN, 15));
            drawCentered(g2, skills, 410);

            g2.setColor(new Color(55, 93, 150));
            g2.setFont(new Font("Arial", Font.BOLD, 17));
            drawCentered(g2, "TOP 3 CAREER MATCHES", 472);
            g2.setColor(new Color(35, 54, 80));
            g2.setFont(new Font("Arial", Font.PLAIN, 15));
            for (int i = 0; i < 3; i++) {
                int index = ranking[i];
                int matchPercent = scores[index] * 100 / QUESTIONS.length;
                drawCentered(g2, String.format(
                    "%d. %s - %d%% (%d/5)",
                    i + 1, CAREERS[index], matchPercent, scores[index]
                ), 505 + i * 28);
            }
            g2.dispose();
        }

        private void drawCentered(Graphics2D g2, String text, int y) {
            java.awt.FontMetrics metrics = g2.getFontMetrics();
            int x = (getWidth() - metrics.stringWidth(text)) / 2;
            g2.drawString(text, x, y);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CareerMatcher::new);
    }

    private static void sortByScore(int[] ranking, int[] scores) {
        for (int i = 0; i < ranking.length - 1; i++) {
            for (int j = i + 1; j < ranking.length; j++) {
                if (scores[ranking[j]] > scores[ranking[i]]) {
                    int temp = ranking[i];
                    ranking[i] = ranking[j];
                    ranking[j] = temp;
                }
            }
        }
    }

}
