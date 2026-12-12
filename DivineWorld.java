import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import javax.swing.*;

public class DivineWorld extends JFrame {

    CardLayout layout;
    JPanel mainPanel;

    Clip music;
    boolean mp3Playing;

    String[] gods = {
        "Lord Rama",
        "Lord Shiva",
        "Lord Hanuman",
        "Lord Vishnu",
        "Lord Krishna",
        "Maa Durga"
    };

    String[] images = {
        "images/rama.jpg",
        "images/shiva.jpg",
        "images/hanuman.jpg",
        "images/vishnu.jpg",
        "images/krishna.jpg", 
    };

    String[] mantras = {
        "Om Shri Ramaya Namah",
        "Om Namah Shivaya",
        "Om Hanumate Namah",
        "Om Namo Narayanaya",
        "Om Krishnaya Vasudevaya Namah",
        "Om Dum Durgayei Namaha"
    };

    String[] quotes = {
        "Truth and righteousness always prevail.",
        "Find peace through meditation and wisdom.",
        "Strength comes from devotion and courage.",
        "Protect goodness and preserve harmony.",
        "Let love and wisdom guide your life.",
        "Divine strength can overcome every challenge."
    };

    String[] aartiFiles = {
        "music/01 - Run [www.AtoZmp3.in].mp3",
        "music/01 - Sardaar [www.AtoZmp3.in].mp3",
        "music/03 - Janda Pai Kapiraju [www.AtoZmp3.in].mp3",
        "music/04 - Gopala Gopala (Theme) [www.AtoZmp3.in].mp3",
        "music/animal_bgm.mp3",
        "music/Soul of Lenin.mp3"
    };

    Color background = new Color(25, 20, 45);

    public DivineWorld() {

        setTitle("DIVINE WORLD - Hindu Devotional App");

        setSize(1000, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        layout = new CardLayout();

        mainPanel = new JPanel(layout);

        createHome();

        createGallery();

        createMantraScreen();

        createQuoteScreen();

        createAartiScreen();

        add(mainPanel);

        layout.show(mainPanel, "HOME");

        setVisible(true);
    }

    // HOME SCREEN

    void createHome() {

        JPanel home = new JPanel(new BorderLayout());

        home.setBackground(background);

        JLabel title = new JLabel(
            "🙏 DIVINE WORLD 🙏",
            JLabel.CENTER
        );

        title.setForeground(new Color(255, 190, 60));

        title.setFont(new Font("Serif", Font.BOLD, 45));

        JLabel subtitle = new JLabel(
            "Explore the Divine World of Hindu Gods",
            JLabel.CENTER
        );

        subtitle.setForeground(Color.WHITE);

        subtitle.setFont(new Font("Serif", Font.ITALIC, 22));

        JPanel heading = new JPanel(new GridLayout(2, 1));

        heading.setBackground(background);

        heading.add(title);

        heading.add(subtitle);

        home.add(heading, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 3, 20, 20));

        grid.setBackground(background);

        grid.setBorder(
            BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        Color[] colors = {
            new Color(190, 90, 30),
            new Color(55, 55, 100),
            new Color(160, 45, 45),
            new Color(35, 100, 150),
            new Color(35, 125, 110),
            new Color(150, 45, 85)
        };

        for (int i = 0; i < gods.length; i++) {

            final int index = i;

            JButton button = new JButton(
                gods[i]
            );

            button.setBackground(colors[i]);

            button.setForeground(Color.WHITE);

            button.setFont(
                new Font("Serif", Font.BOLD, 23)
            );

            button.setFocusPainted(false);

            button.addActionListener(e -> showGod(index));

            grid.add(button);
        }

        home.add(grid, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        bottom.setBackground(background);

        JButton gallery = createButton("GALLERY");

        JButton mantra = createButton("MANTRAS");

        JButton quote = createButton("DAILY QUOTE");

        JButton aarti = createButton("AARTI");

        JButton musicButton = createButton("PLAY MUSIC");

        gallery.addActionListener(e ->
            layout.show(mainPanel, "GALLERY")
        );

        mantra.addActionListener(e ->
            layout.show(mainPanel, "MANTRA")
        );

        quote.addActionListener(e ->
            layout.show(mainPanel, "QUOTE")
        );

        aarti.addActionListener(e ->
            layout.show(mainPanel, "AARTI")
        );

        musicButton.addActionListener(e -> playMusic());

        bottom.add(gallery);

        bottom.add(mantra);

        bottom.add(quote);

        bottom.add(aarti);

        bottom.add(musicButton);

        home.add(bottom, BorderLayout.SOUTH);

        mainPanel.add(home, "HOME");
    }

    // BUTTON DESIGN

    JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        button.setBackground(new Color(255, 180, 50));

        button.setForeground(Color.BLACK);

        button.setFocusPainted(false);

        return button;
    }

    // DEITY SCREEN

    void showGod(int index) {

        JPanel screen = new JPanel(new BorderLayout());

        screen.setBackground(background);

        JLabel title = new JLabel(
            gods[index],
            JLabel.CENTER
        );

        title.setForeground(Color.ORANGE);

        title.setFont(
            new Font("Serif", Font.BOLD, 40)
        );

        screen.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(3, 1));

        center.setBackground(background);

        ImagePanel picture = new ImagePanel(images[index]);

        center.add(picture);

        JLabel mantra = new JLabel(
            mantras[index],
            JLabel.CENTER
        );

        mantra.setFont(
            new Font("Serif", Font.BOLD, 27)
        );

        mantra.setForeground(Color.YELLOW);

        JLabel quote = new JLabel(
            quotes[index],
            JLabel.CENTER
        );

        quote.setFont(
            new Font("Serif", Font.ITALIC, 20)
        );

        quote.setForeground(Color.WHITE);

        center.add(mantra);

        center.add(quote);

        screen.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        bottom.setBackground(background);

        JButton back = createButton("BACK TO HOME");

        back.addActionListener(e ->
            layout.show(mainPanel, "HOME")
        );

        bottom.add(back);

        screen.add(bottom, BorderLayout.SOUTH);

        mainPanel.add(screen, gods[index]);

        layout.show(mainPanel, gods[index]);
    }

    // IMAGE PANEL WITH GLOWING EFFECT

    class ImagePanel extends JPanel {

        BufferedImage image;

        int glow = 0;

        boolean increase = true;

        ImagePanel(String path) {

            setBackground(background);

            setPreferredSize(new Dimension(500, 350));

            try {

                image = ImageIO.read(new File(path));

            } catch (Exception e) {

                System.out.println(
                    "Image not found: " + path
                );
            }

            Timer timer = new Timer(60, e -> {

                if (increase) {
                    glow += 2;
                } else {
                    glow -= 2;
                }

                if (glow >= 30) increase = false;

                if (glow <= 0) increase = true;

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

            int x = getWidth() / 2 - 120;

            int y = getHeight() / 2 - 120;

            g2.setColor(
                new Color(255, 180, 30)
            );

            g2.setStroke(new BasicStroke(5));

            g2.drawOval(
                x - glow,
                y - glow,
                240 + glow * 2,
                240 + glow * 2
            );

            if (image != null) {

                g2.drawImage(
                    image,
                    x,
                    y,
                    240,
                    240,
                    this
                );

            } else {

                g2.setColor(Color.WHITE);

                g2.setFont(
                    new Font("Serif", Font.BOLD, 22)
                );

                g2.drawString(
                    "Add deity image",
                    x + 35,
                    y + 120
                );
            }
        }
    }

    // GALLERY

    void createGallery() {

        JPanel gallery = new JPanel(new GridLayout(2, 3, 15, 15));

        gallery.setBackground(background);

        gallery.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        for (int i = 0; i < gods.length; i++) {

            final int index = i;

            JButton button = createButton(gods[i]);

            button.addActionListener(e -> showGod(index));

            gallery.add(button);
        }

        JPanel container = new JPanel(new BorderLayout());

        container.setBackground(background);

        JLabel heading = new JLabel(
            "DIVINE GALLERY",
            JLabel.CENTER
        );

        heading.setForeground(Color.ORANGE);

        heading.setFont(
            new Font("Serif", Font.BOLD, 35)
        );

        container.add(heading, BorderLayout.NORTH);

        container.add(gallery, BorderLayout.CENTER);

        JButton back = createButton("BACK TO HOME");

        back.addActionListener(e ->
            layout.show(mainPanel, "HOME")
        );

        container.add(back, BorderLayout.SOUTH);

        mainPanel.add(container, "GALLERY");
    }

    // MANTRA SECTION

    void createMantraScreen() {

        JPanel panel = createBasicScreen("DIVINE MANTRAS");

        JTextArea text = new JTextArea();

        text.setEditable(false);

        text.setFont(
            new Font("Serif", Font.BOLD, 22)
        );

        text.setForeground(Color.WHITE);

        text.setBackground(background);

        String content = "";

        for (int i = 0; i < gods.length; i++) {

            content += "\n" + gods[i] + "\n";

            content += mantras[i] + "\n";

            content += "--------------------------\n";
        }

        text.setText(content);

        panel.add(new JScrollPane(text), BorderLayout.CENTER);

        mainPanel.add(panel, "MANTRA");
    }

    // DAILY QUOTE

    void createQuoteScreen() {

        JPanel panel = createBasicScreen("DAILY DIVINE THOUGHT");

        JLabel quote = new JLabel(
            "Click below for a devotional thought",
            JLabel.CENTER
        );

        quote.setFont(
            new Font("Serif", Font.BOLD, 25)
        );

        quote.setForeground(Color.YELLOW);

        JButton generate = createButton("NEW QUOTE");

        generate.addActionListener(e -> {

            int index = new Random().nextInt(quotes.length);

            quote.setText(
                "<html><div style='text-align:center;width:650px;'>"
                + quotes[index]
                + "</div></html>"
            );
        });

        panel.add(quote, BorderLayout.CENTER);

        panel.add(generate, BorderLayout.SOUTH);

        mainPanel.add(panel, "QUOTE");
    }

    // AARTI SECTION

    void createAartiScreen() {

        JPanel panel = createBasicScreen("AARTI & DEVOTIONAL SECTION");

        JPanel center = new JPanel(new BorderLayout());

        center.setBackground(background);

        JLabel status = new JLabel(
            "Choose an Aarti music box",
            JLabel.CENTER
        );

        status.setForeground(Color.YELLOW);

        status.setFont(
            new Font("Serif", Font.BOLD, 20)
        );

        JPanel musicBoxes = new JPanel(new GridLayout(2, 3, 12, 12));

        musicBoxes.setBackground(background);

        musicBoxes.setBorder(
            BorderFactory.createEmptyBorder(20, 40, 20, 40)
        );

        for (int i = 0; i < gods.length; i++) {

            final int index = i;

            JPanel box = new JPanel(new BorderLayout(5, 5));

            box.setBackground(new Color(50, 45, 75));

            box.setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.ORANGE, 2),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
                )
            );

            JLabel deity = new JLabel(
                gods[index],
                JLabel.CENTER
            );

            deity.setForeground(Color.WHITE);

            deity.setFont(
                new Font("Serif", Font.BOLD, 18)
            );

            JButton play = createButton("PLAY");

            play.addActionListener(e ->
                playAarti(index, status)
            );

            box.add(deity, BorderLayout.CENTER);

            box.add(play, BorderLayout.SOUTH);

            musicBoxes.add(box);
        }

        JPanel controls = new JPanel();

        controls.setBackground(background);

        JButton stop = createButton("STOP MUSIC");

        stop.addActionListener(e -> {

            try {
                stopMusic();
                status.setText("Music stopped");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Unable to stop music:\n" + ex.getMessage()
                );
            }
        });

        controls.add(stop);

        center.add(status, BorderLayout.NORTH);

        center.add(musicBoxes, BorderLayout.CENTER);

        center.add(controls, BorderLayout.SOUTH);

        panel.add(center, BorderLayout.CENTER);

        mainPanel.add(panel, "AARTI");
    }

    // COMMON SCREEN

    JPanel createBasicScreen(String headingText) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(background);

        JLabel heading = new JLabel(
            headingText,
            JLabel.CENTER
        );

        heading.setFont(
            new Font("Serif", Font.BOLD, 35)
        );

        heading.setForeground(Color.ORANGE);

        panel.add(heading, BorderLayout.NORTH);

        JButton back = createButton("BACK TO HOME");

        back.addActionListener(e ->
            layout.show(mainPanel, "HOME")
        );

        panel.add(back, BorderLayout.SOUTH);

        return panel;
    }

    // BACKGROUND MUSIC

    void playAarti(int index, JLabel status) {

        try {

            File file = new File(aartiFiles[index]);

            if (file.getName().toLowerCase().endsWith(".mp3")) {
                if (music != null) {
                    music.stop();
                    music.close();
                    music = null;
                }
                playMp3(file);
                status.setText("Playing: " + gods[index] + " Aarti");
                return;
            }

            stopMusic();

            AudioInputStream audio =
                AudioSystem.getAudioInputStream(file);

            music = AudioSystem.getClip();

            music.open(audio);

            music.loop(Clip.LOOP_CONTINUOUSLY);

            status.setText("Playing: " + gods[index] + " Aarti");

        } catch (Exception e) {

            status.setText("Unable to play: " + aartiFiles[index]);

            JOptionPane.showMessageDialog(
                this,
                "Unable to play audio:\n" + aartiFiles[index]
                + "\n" + e.getMessage()
            );
        }
    }

    void stopMusic() throws IOException {

        if (music != null) {

            music.stop();

            music.close();

            music = null;
        }
        if (mp3Playing) {
            new ProcessBuilder(
                getWindowsMediaPlayer().getAbsolutePath(),
                "/Stop"
            ).start();
            mp3Playing = false;
        }
    }
File getWindowsMediaPlayer() throws IOException {
        String[] programFilesRoots = {
            System.getenv("ProgramFiles(x86)"),
            System.getenv("ProgramFiles")
        };
        for (String root : programFilesRoots) {
            if (root != null) {
                File player = new File(
                    root,
                    "Windows Media Player\\wmplayer.exe"
                );
                if (player.isFile()) {
                    return player;
                }
            }
        }
throw new IOException("Windows Media Player is not installed.");
    }
    void playMp3(File file) throws IOException {
        if (!file.isFile()) {
            throw new IOException("Audio file does not exist.");
        }
        new ProcessBuilder(
            getWindowsMediaPlayer().getAbsolutePath(),
            "/Play",
            file.getAbsolutePath()
        ).start();
        mp3Playing = true;
    }

    void playMusic() {

        try {

            playMp3(new File(aartiFiles[0]));

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to play music:\n" + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new DivineWorld();       
        });
    }
}