import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class ProjectFinder extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final Color PAGE_BACKGROUND = new Color(239, 246, 255);
    private static final Color ACCENT = new Color(45, 93, 150);

    private static final String[] PROJECTS = {
        "Student Management System",
        "Library Management System",
        "Personal Portfolio Website",
        "Weather Application",
        "Quiz Application",
        "Expense Tracker",
        "Chat Application",
        "AI-Based Recommendation System",
        "College Attendance System",
        "Online Learning Platform"
    };

    private static final String[][] REQUIRED_SKILLS = {
        { "java", "sql" },
        { "java", "sql" },
        { "html", "css", "javascript" },
        { "python", "api" },
        { "java", "html" },
        { "java", "sql" },
        { "java", "networking" },
        { "python", "machine learning" },
        { "java", "sql" },
        { "html", "css", "javascript" }
    };

    private final JTextField nameField = new JTextField(28);
    private final JTextArea skillsField = new JTextArea(4, 28);

    private ProjectFinder() {
        setTitle("College Project Recommender");
        setSize(760, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(createInputScreen());
        setVisible(true);
    }

    private JPanel createInputScreen() {
        JPanel page = new JPanel(new BorderLayout(16, 16));
        page.setBackground(PAGE_BACKGROUND);
        page.setBorder(BorderFactory.createEmptyBorder(30, 45, 30, 45));

        JLabel title = new JLabel("COLLEGE PROJECT RECOMMENDER", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(35, 54, 80));
        page.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(205, 220, 238), 2),
            BorderFactory.createEmptyBorder(26, 30, 26, 30)
        ));
        form.setLayout(new javax.swing.BoxLayout(form, javax.swing.BoxLayout.Y_AXIS));

        JLabel intro = new JLabel("Enter your details to find suitable projects.");
        intro.setAlignmentX(CENTER_ALIGNMENT);
        intro.setFont(new Font("Arial", Font.PLAIN, 16));
        form.add(intro);
        form.add(javax.swing.Box.createVerticalStrut(24));

        JLabel nameLabel = new JLabel("Your name");
        nameLabel.setAlignmentX(LEFT_ALIGNMENT);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        form.add(nameLabel);
        nameField.setFont(new Font("Arial", Font.PLAIN, 16));
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        form.add(nameField);
        form.add(javax.swing.Box.createVerticalStrut(20));

        JLabel skillsLabel = new JLabel("Your skills (separate them with commas)");
        skillsLabel.setAlignmentX(LEFT_ALIGNMENT);
        skillsLabel.setFont(new Font("Arial", Font.BOLD, 15));
        form.add(skillsLabel);
        skillsField.setFont(new Font("Arial", Font.PLAIN, 16));
        skillsField.setLineWrap(true);
        skillsField.setWrapStyleWord(true);
        JScrollPane skillsScroll = new JScrollPane(skillsField);
        skillsScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        form.add(skillsScroll);
        form.add(javax.swing.Box.createVerticalStrut(8));

        JLabel examples = new JLabel("Example: Java, HTML, CSS, Python");
        examples.setAlignmentX(LEFT_ALIGNMENT);
        examples.setFont(new Font("Arial", Font.ITALIC, 13));
        examples.setForeground(Color.DARK_GRAY);
        form.add(examples);
        form.add(javax.swing.Box.createVerticalGlue());

        JButton findButton = new JButton("Find projects");
        findButton.setAlignmentX(CENTER_ALIGNMENT);
        findButton.setFont(new Font("Arial", Font.BOLD, 15));
        findButton.setBackground(ACCENT);
        findButton.setForeground(Color.WHITE);
        findButton.setFocusPainted(false);
        findButton.addActionListener(event -> findProjects());
        form.add(findButton);

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.add(form);
        page.add(center, BorderLayout.CENTER);
        return page;
    }

    private void findProjects() {
        String name = nameField.getText().trim();
        String skillsInput = skillsField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter your name.", "Name required",
                JOptionPane.INFORMATION_MESSAGE
            );
            nameField.requestFocusInWindow();
            return;
        }
        if (skillsInput.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter at least one skill.", "Skills required",
                JOptionPane.INFORMATION_MESSAGE
            );
            skillsField.requestFocusInWindow();
            return;
        }

        String userSkills = skillsInput.toLowerCase(Locale.ROOT);
        int[] matchedCounts = new int[PROJECTS.length];
        int bestIndex = -1;
        int bestMatch = 0;
        int totalRecommendations = 0;

        for (int i = 0; i < PROJECTS.length; i++) {
            int matched = countMatches(userSkills, REQUIRED_SKILLS[i]);
            matchedCounts[i] = matched;
            if (matched > 0) {
                totalRecommendations++;
                if (matched > bestMatch
                    || (matched == bestMatch
                        && (bestIndex < 0
                            || REQUIRED_SKILLS[i].length < REQUIRED_SKILLS[bestIndex].length))) {
                    bestMatch = matched;
                    bestIndex = i;
                }
            }
        }

        if (bestIndex < 0) {
            bestIndex = 0;
        }
        showResults(buildReport(
            name, userSkills, matchedCounts, bestIndex, bestMatch, totalRecommendations
        ));
    }

    private String buildReport(String name, String userSkills, int[] matchedCounts,
                               int bestIndex, int bestMatch, int totalRecommendations) {
        StringBuilder report = new StringBuilder();
        report.append("Student: ").append(name).append("\n\n");
        report.append("Best project match: ").append(PROJECTS[bestIndex]).append('\n');
        report.append("Skill match: ").append(bestMatch).append(" of ")
            .append(REQUIRED_SKILLS[bestIndex].length).append(" required skills\n");
        report.append("Required skills: ")
            .append(String.join(", ", REQUIRED_SKILLS[bestIndex])).append("\n\n");

        if (totalRecommendations == 0) {
            report.append("No matching projects found.\n");
            report.append("Try skills such as Java, Python, HTML, CSS, SQL, or API.\n\n");
            report.append("Skills to learn for this project:\n");
            appendMissingSkills(report, userSkills, bestIndex);
        } else {
            report.append("Total suggested projects: ")
                .append(totalRecommendations).append("\n\n");
            report.append("PROJECT RECOMMENDATIONS\n\n");

            for (int i = 0; i < PROJECTS.length; i++) {
                if (matchedCounts[i] == 0) {
                    continue;
                }
                report.append(PROJECTS[i]).append('\n');
                report.append("Matched skills: ").append(matchedCounts[i]).append(" of ")
                    .append(REQUIRED_SKILLS[i].length).append('\n');
                report.append("Required skills: ")
                    .append(String.join(", ", REQUIRED_SKILLS[i])).append('\n');
                if (matchedCounts[i] == REQUIRED_SKILLS[i].length) {
                    report.append("Status: All listed skills matched.\n\n");
                } else {
                    report.append("Skills to learn: ");
                    appendMissingSkills(report, userSkills, i);
                    report.append('\n');
                }
            }
        }
        return report.toString();
    }

    private void appendMissingSkills(StringBuilder report, String userSkills, int projectIndex) {
        boolean first = true;
        for (String required : REQUIRED_SKILLS[projectIndex]) {
            if (!containsSkill(userSkills, required)) {
                if (!first) {
                    report.append(", ");
                }
                report.append(required);
                first = false;
            }
        }
        if (first) {
            report.append("None");
        }
        report.append('\n');
    }

    private void showResults(String report) {
        JPanel page = new JPanel(new BorderLayout(14, 14));
        page.setBackground(PAGE_BACKGROUND);
        page.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));

        JLabel title = new JLabel("PROJECT RECOMMENDATIONS", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(35, 54, 80));
        page.add(title, BorderLayout.NORTH);

        JTextArea reportArea = new JTextArea(report);
        reportArea.setEditable(false);
        reportArea.setLineWrap(true);
        reportArea.setWrapStyleWord(true);
        reportArea.setFont(new Font("Arial", Font.PLAIN, 16));
        reportArea.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        JScrollPane reportScroll = new JScrollPane(reportArea);
        page.add(reportScroll, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        JButton editButton = new JButton("Edit details");
        editButton.addActionListener(event -> setContentPane(createInputScreen()));
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(event -> dispose());
        buttons.add(editButton);
        buttons.add(closeButton);
        page.add(buttons, BorderLayout.SOUTH);

        setContentPane(page);
        revalidate();
        repaint();
    }

    private static int countMatches(String userSkills, String[] requiredSkills) {
        int matched = 0;
        for (String skill : requiredSkills) {
            if (containsSkill(userSkills, skill)) {
                matched++;
            }
        }
        return matched;
    }

    private static boolean containsSkill(String userSkills, String skill) {
        for (String entered : userSkills.split("[,;]")) {
            if (entered.trim().equals(skill)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProjectFinder::new);
    }
}
