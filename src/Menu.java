import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// Assuming Level1.java and Platform.java are in the same package or imported
// If Level1 and Platform are in a package, e.g., com.mygame.levels, you would add:
// import com.mygame.levels.Level1;
// import com.mygame.levels.Platform;

public class Menu extends JFrame {
    private static final Color BUTTON_TEXT_COLOR = Color.WHITE;
    private BufferedImage backgroundImage;
    private Font pixelFont;
    private JPanel mainPanel;
    private JPanel levelSelectPanel;
    private JPanel aboutPanel;
    private JPanel helpPanel;

    public Menu() {
        loadFont();
        setupFrame();
        createMainMenu();
        createLevelSelectMenu();
        createAboutPanel();
        createHelpPanel();
        showMainMenu();
    }

    private void loadFont() {
        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT,
                    new File("E:\\Java\\Cipicel's Journey\\assets\\fonts\\PressStart2P-Regular.ttf"));
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(pixelFont);
        } catch (IOException | FontFormatException e) {
            e.printStackTrace();
            pixelFont = new Font("Arial", Font.BOLD, 72);
        }
    }

    private void setupFrame() {
        setTitle("Cipicel's Journey");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1920, 1080);
        setLocationRelativeTo(null);
        setResizable(false);

        try {
            backgroundImage = ImageIO.read(new File("E:\\Java\\Cipicel's Journey\\assets\\images\\background.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void createMainMenu() {
        mainPanel = createBackgroundPanel();

        JLabel titleLabel = createPixelArtLabel("Cipicel's Journey", 80);
        titleLabel.setBounds(260, 100, 1400, 160);
        mainPanel.add(titleLabel);

        String[] buttonTexts = {"Play", "Help", "About", "Exit"};
        int buttonY = 400;

        for (String text : buttonTexts) {
            JButton button = createPixelArtButton(text);
            button.setBounds(660, buttonY, 600, 120);
            button.addActionListener(createMainMenuListener(text));
            mainPanel.add(button);
            buttonY += 140;
        }
    }

    private ActionListener createMainMenuListener(String buttonText) {
        return e -> {
            switch (buttonText) {
                case "Play":
                    showLevelSelect();
                    break;
                case "Help":
                    showHelpPanel();
                    break;
                case "About":
                    showAboutPanel();
                    break;
                case "Exit":
                    System.exit(0);
                    break;
            }
        };
    }

    private void createLevelSelectMenu() {
        levelSelectPanel = createBackgroundPanel();

        JLabel titleLabel = createPixelArtLabel("Select Level", 80);
        titleLabel.setBounds(260, 100, 1400, 160);
        levelSelectPanel.add(titleLabel);

        String[] buttonTexts = {"Level 1", "Level 2", "Back"};
        int buttonY = 400;

        for (String text : buttonTexts) {
            JButton button = createPixelArtButton(text);
            button.setBounds(660, buttonY, 600, 120);
            button.addActionListener(createLevelSelectListener(text)); // This listener will be modified
            levelSelectPanel.add(button);
            buttonY += 140;
        }
    }

    private void createAboutPanel() {
        aboutPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
                g.setColor(new Color(20, 20, 20, 200));
                g.fillRect(200, 50, 1520, 850);
            }
        };
        aboutPanel.setLayout(null);

        JLabel titleLabel = createPixelArtLabel("About", 80);
        titleLabel.setBounds(260, 80, 1400, 160);
        aboutPanel.add(titleLabel);

        String[] infoLines = {
                "Cipicel's Journey",
                "Version 1.0",
                "",
                "A challenging platformer adventure",
                "where Cipicel must overcome",
                "obstacles and collect treasures ",
                "across exciting levels.",
                "",
                "Created by: Mitrica Alexandru"
        };

        int y = 200;
        for (String line : infoLines) {
            JLabel infoLabel = createPixelArtLabel(line, 40);
            infoLabel.setBounds(260, y, 1400, 80);
            aboutPanel.add(infoLabel);
            y += 70;
        }

        JButton backButton = createPixelArtButton("Back");
        backButton.setBounds(660, 900, 600, 120);
        backButton.addActionListener(e -> showMainMenu());
        aboutPanel.add(backButton);
    }

    private void createHelpPanel() {
        helpPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
                g.setColor(new Color(20, 20, 20, 200));
                g.fillRect(200, 50, 1520, 850);
            }
        };
        helpPanel.setLayout(null);

        JLabel titleLabel = createPixelArtLabel("Controls", 80);
        titleLabel.setBounds(260, 80, 1400, 160);
        helpPanel.add(titleLabel);

        String[] controlsInfo = {
                "Movement Controls:",
                "",
                "A / Left Arrow - Move Left",
                "D / Right Arrow - Move Right",
                "W / Up Arrow - Jump",
                "",
                "ESC - Pause Game"
        };

        int y = 200;
        for (String line : controlsInfo) {
            JLabel infoLabel = createPixelArtLabel(line, 40);
            infoLabel.setBounds(260, y, 1400, 80);
            helpPanel.add(infoLabel);
            y += 70;
        }

        JButton backButton = createPixelArtButton("Back");
        backButton.setBounds(660, 900, 600, 120);
        backButton.addActionListener(e -> showMainMenu());
        helpPanel.add(backButton);
    }


    private JPanel createBackgroundPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        panel.setLayout(null);
        return panel;
    }

    // New method to handle starting Level 1
    private void startGameLevel1() {
    System.out.println("Starting Level 1...");
    
    // Create the Level1 panel
    Level1 level1Instance = new Level1();
    
    // Hide the menu and show the level
    setContentPane(level1Instance);
    
    // Add a way to return to the menu with Escape key
    level1Instance.addKeyListener(new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                level1Instance.stopTimer(); // Stop the game loop
                showMainMenu(); // Return to main menu
            }
        }
    });
    
    // Important: request focus so keyboard input works right away
    level1Instance.requestFocusInWindow();
    
    // Refresh the display
    revalidate();
    repaint();
}

// Add this new method to handle starting Level 2
private void startGameLevel2() {
    System.out.println("Starting Level 2...");
    
    // Create the Level2 panel
    Level2 level2Instance = new Level2();
    
    // Hide the menu and show the level
    setContentPane(level2Instance);
    
    // Add a way to return to the menu with Escape key
    level2Instance.addKeyListener(new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                level2Instance.stopTimer(); // Stop the game loop
                showMainMenu(); // Return to main menu
            }
        }
    });
    
    // Important: request focus so keyboard input works right away
    level2Instance.requestFocusInWindow();
    
    // Refresh the display
    revalidate();
    repaint();
}

// Now modify the createLevelSelectListener method to call startGameLevel2 when "Level 2" is clicked
private ActionListener createLevelSelectListener(String buttonText) {
    return e -> {
        switch (buttonText) {
            case "Level 1":
                startGameLevel1(); // Call the method to start Level 1
                break;
            case "Level 2":
                startGameLevel2(); // Call the new method to start Level 2
                break;
            case "Back":
                showMainMenu();
                break;
        }
    };
}

    private void showMainMenu() {
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }

    private void showLevelSelect() {
        setContentPane(levelSelectPanel);
        revalidate();
        repaint();
    }

    private void showAboutPanel() {
        setContentPane(aboutPanel);
        revalidate();
        repaint();
    }

    private void showHelpPanel() {
        setContentPane(helpPanel);
        revalidate();
        repaint();
    }

    private JLabel createPixelArtLabel(String text, int size) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(pixelFont.deriveFont(Font.PLAIN, size));
        label.setForeground(Color.WHITE);
        return label;
    }

    private JButton createPixelArtButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);

                setContentAreaFilled(false);
                setBorderPainted(false);

                if (getModel().isRollover()) {
                    g2.setColor(new Color(20, 20, 20, 200));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                }

                g2.setFont(pixelFont.deriveFont(Font.PLAIN, 40f));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;

                g2.setColor(Color.BLACK);
                g2.drawString(getText(), x + 3, y + 3);

                g2.setColor(BUTTON_TEXT_COLOR);
                g2.drawString(getText(), x, y);

                g2.dispose();
            }
        };

        button.setFont(pixelFont.deriveFont(Font.PLAIN, 40f));
        button.setForeground(BUTTON_TEXT_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Menu menu = new Menu();
            menu.setVisible(true);
        });
    }
}