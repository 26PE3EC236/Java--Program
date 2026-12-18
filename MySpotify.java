import javax.swing.*;
import javax.sound.sampled.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;

public class MySpotify extends JFrame {

    Color green = new Color(30, 215, 96);
    Color background = new Color(18, 18, 18);

    JLabel albumCover;
    JTextArea lyricsArea;

    JButton playButton;

    JSlider progressBar;

    Clip clip;

    Timer timer;

    boolean playing = false;

    List<String> lyricLines = new ArrayList<>();
    List<Long> lyricTimes = new ArrayList<>();

    int currentLyric = -1;

    MySpotify() {

        setTitle("My Spotify");
        setSize(1000, 700);
        setMinimumSize(new Dimension(700, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(1, 2));

        // LEFT PANEL - SPOTIFY LOGO

        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(background);

        GridBagConstraints logoConstraints = new GridBagConstraints();
        logoConstraints.fill = GridBagConstraints.BOTH;
        logoConstraints.weightx = 1.0;
        logoConstraints.weighty = 1.0;
        leftPanel.add(new SpotifyLogo(), logoConstraints);

        // RIGHT PANEL

        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(background);

        rightPanel.setLayout(
            new BoxLayout(rightPanel, BoxLayout.Y_AXIS)
        );

        rightPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // ALBUM COVER

        albumCover = new JLabel(
            "ADD ALBUM COVER",
            SwingConstants.CENTER
        );

        albumCover.setPreferredSize(new Dimension(250, 250));
        albumCover.setMinimumSize(new Dimension(100, 100));
        albumCover.setMaximumSize(new Dimension(250, 250));

        albumCover.setOpaque(true);
        albumCover.setBackground(new Color(40, 40, 40));
        albumCover.setForeground(green);

        albumCover.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        albumCover.setAlignmentX(Component.CENTER_ALIGNMENT);

        albumCover.addMouseListener(
            new MouseAdapter() {

                public void mouseClicked(MouseEvent e) {
                    chooseCover();
                }
            }
        );

        rightPanel.add(albumCover);

        rightPanel.add(Box.createVerticalStrut(15));

        // LYRICS HEADING

        JLabel heading = new JLabel("LYRICS");

        heading.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        heading.setForeground(green);

        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        rightPanel.add(heading);

        rightPanel.add(Box.createVerticalStrut(10));

        // LYRICS AREA

        lyricsArea = new JTextArea();

        lyricsArea.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        lyricsArea.setForeground(Color.WHITE);
        lyricsArea.setBackground(new Color(30, 30, 30));

        lyricsArea.setEditable(false);
        lyricsArea.setLineWrap(true);
        lyricsArea.setWrapStyleWord(true);

        lyricsArea.setMargin(
            new Insets(12, 12, 12, 12)
        );

        JScrollPane scroll = new JScrollPane(lyricsArea);

        scroll.setBorder(null);

        rightPanel.add(scroll);

        // MUSIC PROGRESS

        progressBar = new JSlider(0, 1000, 0);

        progressBar.setBackground(background);
        progressBar.setForeground(green);

        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(progressBar);

        // MUSIC BUTTONS

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 5)
        );

        buttons.setBackground(background);

        JButton loadSong = new JButton("LOAD SONG");
        JButton loadLyrics = new JButton("LOAD LYRICS");
        playButton = new JButton("PLAY");
        JButton uploadCover = new JButton("COVER");

        styleButton(loadSong);
        styleButton(loadLyrics);
        styleButton(playButton);
        styleButton(uploadCover);

        buttons.add(loadSong);
        buttons.add(playButton);
        buttons.add(loadLyrics);
        buttons.add(uploadCover);

        rightPanel.add(buttons);

        add(leftPanel);
        add(rightPanel);

        // BUTTON ACTIONS

        loadSong.addActionListener(e -> chooseSong());

        loadLyrics.addActionListener(e -> chooseLyrics());

        uploadCover.addActionListener(e -> chooseCover());

        playButton.addActionListener(e -> togglePlay());

        // PROGRESS BAR

        progressBar.addChangeListener(e -> {

            if (clip != null && progressBar.getValueIsAdjusting()) {

                long position =
                    clip.getMicrosecondLength()
                    * progressBar.getValue() / 1000;

                clip.setMicrosecondPosition(position);

                updateLyrics(position);
            }
        });

        // TIMER FOR SYNCHRONIZED LYRICS

        timer = new Timer(100, e -> updatePlayer());

        timer.start();

        setVisible(true);
    }

    // BUTTON DESIGN

    void styleButton(JButton button) {

        button.setForeground(green);
        button.setBackground(new Color(35, 35, 35));

        button.setFocusPainted(false);

        button.setBorder(
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        );

        button.setFont(
            new Font("Arial", Font.BOLD, 11)
        );
    }

    // LOAD SONG

    void chooseSong() {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileFilter(
            new FileNameExtensionFilter(
                "WAV Audio Files", "wav"
            )
        );

        if (chooser.showOpenDialog(this)
            == JFileChooser.APPROVE_OPTION) {

            Clip loadedClip = null;

            try (AudioInputStream audio =
                    AudioSystem.getAudioInputStream(
                        chooser.getSelectedFile()
                    )) {
                loadedClip = AudioSystem.getClip();
                loadedClip.open(audio);
            } catch (Exception ex) {
                if (loadedClip != null) {
                    loadedClip.close();
                }

                JOptionPane.showMessageDialog(
                    this,
                    "Unable to load audio. Please select a WAV file."
                );
                return;
            }

            if (clip != null) {
                clip.stop();
                clip.close();
            }

            clip = loadedClip;

            playing = false;

            playButton.setText("PLAY");

            progressBar.setValue(0);

            currentLyric = -1;
        }
    }

    // PLAY / PAUSE

    void togglePlay() {

        if (clip == null) {

            JOptionPane.showMessageDialog(
                this, "Please load a song first!"
            );

            return;
        }

        if (playing) {

            clip.stop();

            playing = false;

            playButton.setText("PLAY");

        } else {

            if (clip.getFramePosition()
                >= clip.getFrameLength()) {

                clip.setFramePosition(0);
            }

            clip.start();

            playing = true;

            playButton.setText("PAUSE");
        }
    }

    // LOAD ALBUM COVER

    void chooseCover() {

        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this)
            == JFileChooser.APPROVE_OPTION) {

            try {

                BufferedImage image = ImageIO.read(
                    chooser.getSelectedFile()
                );

                if (image != null) {
                    int sourceSize = Math.min(
                        image.getWidth(), image.getHeight()
                    );
                    int sourceX = (image.getWidth() - sourceSize) / 2;
                    int sourceY = (image.getHeight() - sourceSize) / 2;
                    BufferedImage squareImage =
                        new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
                    Graphics2D graphics = squareImage.createGraphics();

                    try {
                        graphics.setRenderingHint(
                            RenderingHints.KEY_INTERPOLATION,
                            RenderingHints.VALUE_INTERPOLATION_BICUBIC
                        );
                        graphics.drawImage(
                            image,
                            0, 0, 250, 250,
                            sourceX, sourceY,
                            sourceX + sourceSize, sourceY + sourceSize,
                            null
                        );
                    } finally {
                        graphics.dispose();
                    }

                    albumCover.setText("");

                    albumCover.setIcon(
                        new ImageIcon(squareImage)
                    );
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                    this, "Unable to load image!"
                );
            }
        }
    }

    // LOAD SYNCHRONIZED LYRICS

    void chooseLyrics() {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileFilter(
            new FileNameExtensionFilter(
                "LRC Lyrics Files", "lrc"
            )
        );

        if (chooser.showOpenDialog(this)
            == JFileChooser.APPROVE_OPTION) {

            lyricLines.clear();
            lyricTimes.clear();

            try (BufferedReader reader =
                new BufferedReader(
                    new FileReader(chooser.getSelectedFile())
                )) {

                String line;

                while ((line = reader.readLine()) != null) {

                    if (line.matches(
                        "^\\[\\d{2}:\\d{2}\\.\\d{2,3}\\].*"
                    )) {

                        int end = line.indexOf("]");

                        String time = line.substring(1, end);

                        String[] parts = time.split(":");

                        double seconds =
                            Double.parseDouble(parts[0]) * 60
                            + Double.parseDouble(parts[1]);

                        lyricTimes.add(
                            (long)(seconds * 1000)
                        );

                        lyricLines.add(
                            line.substring(end + 1)
                        );
                    }
                }

                currentLyric = -1;

                lyricsArea.setText("");

                for (String text : lyricLines) {
                    lyricsArea.append(text + "\n");
                }

                lyricsArea.setCaretPosition(0);

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                    this, "Unable to load lyrics!"
                );
            }
        }
    }

    // UPDATE PLAYER

    void updatePlayer() {

        if (clip == null) return;

        long position = clip.getMicrosecondPosition();

        long duration = clip.getMicrosecondLength();

        if (duration > 0) {

            int value = (int)(
                position * 1000 / duration
            );

            if (!progressBar.getValueIsAdjusting()) {
                progressBar.setValue(value);
            }
        }

        updateLyrics(position);

        if (!clip.isRunning()
            && playing
            && position >= duration - 100000) {

            playing = false;

            playButton.setText("PLAY");
        }
    }

    // UPDATE LYRICS ACCORDING TO SONG TIME

    void updateLyrics(long position) {

        if (lyricTimes.isEmpty()) return;

        int active = -1;

        for (int i = 0; i < lyricTimes.size(); i++) {

            if (position / 1000 >= lyricTimes.get(i)) {
                active = i;
            } else {
                break;
            }
        }

        if (active != currentLyric && active >= 0) {

            currentLyric = active;

            try {

                int start = 0;

                for (int i = 0; i < active; i++) {
                    start += lyricLines.get(i).length() + 1;
                }

                int end = start + lyricLines.get(active).length();

                lyricsArea.setCaretPosition(start);

                lyricsArea.moveCaretPosition(end);

            } catch (Exception ignored) {
            }
        }
    }

    // SPOTIFY LOGO

    class SpotifyLogo extends JPanel {

        SpotifyLogo() {

            setOpaque(false);

            setPreferredSize(
                new Dimension(450, 450)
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

            int size = Math.min(
                getWidth(), getHeight()
            ) - 10;

            if (size <= 0) {
                g2.dispose();
                return;
            }

            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;

            float scale = size / 350f;

            g2.setColor(green);

            g2.fillOval(x, y, size, size);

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