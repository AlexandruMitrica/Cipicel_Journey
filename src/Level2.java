import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;


public class Level2 extends JPanel implements ActionListener, KeyListener {
    private List<Platform> platforms = new ArrayList<>();
    private List<BackgroundObject> backgroundObjects = new ArrayList<>();
    private List<Enemy> enemies = new ArrayList<>();
    private List<Coin> coins = new ArrayList<>();  // Add a list for coins
    private Timer timer;

    // Map properties
    private int mapWidth;
    private int mapHeight;
    private int tileWidth = 32;
    private int tileHeight = 32;

    // Player
    private Player player;

    // Camera properties
    private int cameraX = 0;
    private int cameraY = 0;

    // Parallax background
    private BufferedImage[] parallaxLayers;
    private float[] parallaxFactors = {0.1f, 0.3f, 0.5f, 0.7f};

    // Game UI
    private GameUI gameUI;

    // Sun
    private int sunX = 200;
    private int sunY = 100;
    private int sunRadius = 60;

    public Level2() {
        setPreferredSize(new Dimension(1920, 1080));
        setBackground(new Color(135, 206, 235)); // Sky blue
        setFocusable(true);
        addKeyListener(this);

        // Create player
        player = new Player();

        // Create GameUI
        gameUI = new GameUI(player);

        // Create level based on ASCII map
        createLevelFromASCII();

        // Start the game loop
        timer = new Timer(16, this);
        timer.start();
    }

    private void createLevelFromASCII() {
        // ASCII map representation
        String[] asciiMap = {
                "SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS",
                "SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS",
                "SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS",
                "SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS",
                "SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS",
                "SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS",
                "SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS",
                "SSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS",
                "SSSSPSSSSCCCCSSSSSESSSSSSSSSSSSSSSSSSSSSSSSSSCCCSSSSSSGGGSSSSSSSSSSSSSCCCCCSSSSSSSSSSSESSSSSESSSSESSSSSSSSSSSSESSSSCCCCSSSESSSSSSSESSSSSSSSSSSSSSSSSSSSSSSSSSCCCSSSSSSSESSSSSSSS",
                "GGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGSSSSSSGGGGGGGGGGGSSSSSSSSSSSSSGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGSSSSGGGGSSSSGGGGGGGGGGGGGGGGGGGGGGG",
                "GGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGSSSSSSSSSSSSGGGGGGGGGGGGGGGGGGGGGGG",
                "GGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGSSSSSSSSSSSSGGGGGGGGGGGGGGGGGGGGGGG",
                "GGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGSSSSSSSSSSSSGGGGGGGGGGGGGGGGGGGGGGG"
        };

        // Set map dimensions based on ASCII map
        mapWidth = asciiMap[0].length();
        mapHeight = asciiMap.length;

        // Clear existing objects
        platforms.clear();
        enemies.clear();
        backgroundObjects.clear();
        coins.clear();  // Clear coins list

        // Create objects based on ASCII map
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                char tile = asciiMap[y].charAt(x);

                switch (tile) {
                    case 'G': // Ground
                        // Create ground platform
                        createGroundPlatform(x, y);
                        break;
                    case 'P': // Player
                        // Set player position
                        player.setX(x * tileWidth);
                        player.setY(y * tileHeight);
                        break;
                    case 'E': // Enemy
                        // Create enemy
                        enemies.add(new Enemy("slime", x * tileWidth, y * tileHeight, 50, 30, 150));
                        break;
                    case 'C': // Coin
                        // Create coin
                        coins.add(new Coin(x * tileWidth, y * tileHeight));
                        break;
                }
            }
        }

        // Add decorative elements
        addDecorations();

        System.out.println("Created level with " + platforms.size() + " platforms and " +
                enemies.size() + " enemies and " + backgroundObjects.size() +
                " background objects and " + coins.size() + " coins");
    }

    private void createGroundPlatform(int x, int y) {
        // Check if we can extend an existing platform
        boolean extended = false;

        // Try to extend the last platform if it's adjacent
        if (!platforms.isEmpty()) {
            Platform lastPlatform = platforms.get(platforms.size() - 1);
            int lastX = lastPlatform.getX() / tileWidth;
            int lastY = lastPlatform.getY() / tileHeight;
            int lastWidth = lastPlatform.getWidth() / tileWidth;

            // If the new tile is directly to the right of the last platform and on the same row
            if (lastY == y && lastX + lastWidth == x) {
                // Extend the last platform
                platforms.set(platforms.size() - 1,
                        new Platform(lastPlatform.getX(), lastPlatform.getY(),
                                lastPlatform.getWidth() + tileWidth, tileHeight));
                extended = true;
            }
        }

        // If we couldn't extend, create a new platform
        if (!extended) {
            platforms.add(new Platform(x * tileWidth, y * tileHeight, tileWidth, tileHeight));
        }
    }

    private void addDecorations() {
        // Add bushes along the ground
        for (int i = 0; i < 20; i++) {
            int x = (int)(Math.random() * mapWidth * tileWidth);
            // Find the ground level at this x position
            int groundY = findGroundLevel(x);
            if (groundY > 0) {
                backgroundObjects.add(new BackgroundObject("bush", x, groundY - 40, 80, 40));
            }
        }

        // Add clouds in the sky
        for (int i = 0; i < 15; i++) {
            int x = (int)(Math.random() * mapWidth * tileWidth);
            int y = (int)(Math.random() * 150) + 50;
            int width = (int)(Math.random() * 100) + 100;
            int height = (int)(Math.random() * 40) + 30;
            backgroundObjects.add(new BackgroundObject("cloud", x, y, width, height));
        }
    }

    private int findGroundLevel(int x) {
        // Find the top of the ground at the given x coordinate
        for (Platform platform : platforms) {
            if (x >= platform.getX() && x < platform.getX() + platform.getWidth()) {
                return platform.getY();
            }
        }
        return mapHeight * tileHeight; // Return bottom of map if no ground found
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw sky
        g.setColor(new Color(135, 206, 235)); // Sky blue
        g.fillRect(0, 0, getWidth(), getHeight());

        // Draw sun
        drawSun(g);

        // Draw clouds (the ones that are BackgroundObjects)
        for (BackgroundObject obj : backgroundObjects) {
            if (obj.getType().equals("cloud")) {
                drawCloud(g, (int)obj.getX() - cameraX, (int)obj.getY() - cameraY, obj.getWidth(), obj.getHeight());
            }
        }

        // Draw distant mountains or hills for parallax
        drawDistantMountains(g);

        // Draw ground platforms
        for (Platform platform : platforms) {
            drawGroundPlatform(g, platform);
        }

        // Draw bushes (the ones that are BackgroundObjects)
        for (BackgroundObject obj : backgroundObjects) {
            if (obj.getType().equals("bush")) {
                drawBush(g, (int)obj.getX() - cameraX, (int)obj.getY() - cameraY, obj.getWidth(), obj.getHeight());
            }
        }

        // Draw coins
        for (Coin coin : coins) {
            if (!coin.isCollected()) {
                coin.draw(g, cameraX, cameraY);
            }
        }

        // Draw enemies
        for (Enemy enemy : enemies) {
            enemy.draw(g, cameraX, cameraY);
        }

        // Draw player
        player.draw(g, cameraX, cameraY);

        // Draw UI
        gameUI.draw(g, this);
    }

    private void drawSun(Graphics g) {
        // Create a bright yellow sun with gradient
        Graphics2D g2d = (Graphics2D) g;

        // Create a radial gradient for the sun
        RadialGradientPaint sunGradient = new RadialGradientPaint(
                new Point(sunX - cameraX / 4, sunY), // Position adjusted for parallax
                sunRadius,
                new float[]{0.0f, 0.7f, 1.0f},
                new Color[]{
                        new Color(255, 255, 200), // Bright center
                        new Color(255, 200, 0),   // Middle
                        new Color(255, 150, 0)    // Edge
                }
        );

        g2d.setPaint(sunGradient);
        g2d.fillOval(sunX - cameraX / 4 - sunRadius, sunY - sunRadius, sunRadius * 2, sunRadius * 2);

        // Add a subtle glow effect
        AlphaComposite alphaComposite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f);
        g2d.setComposite(alphaComposite);
        g2d.fillOval(sunX - cameraX / 4 - sunRadius - 20, sunY - sunRadius - 20, (sunRadius + 20) * 2, (sunRadius + 20) * 2);

        // Reset composite
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
    }

    private void drawCloud(Graphics g, int x, int y, int width, int height) {
        g.setColor(new Color(255, 255, 255, 220));

        // Draw a fluffy cloud using multiple overlapping ovals
        int cloudPartSize = height;
        g.fillOval(x, y, cloudPartSize, cloudPartSize);
        g.fillOval(x + width/4, y - height/4, cloudPartSize, cloudPartSize);
        g.fillOval(x + width/2, y, cloudPartSize, cloudPartSize);
        g.fillOval(x + width/4, y + height/4, cloudPartSize, cloudPartSize);
        g.fillOval(x + 3*width/4, y, cloudPartSize, cloudPartSize);
    }

    private void drawDistantMountains(Graphics g) {
        // Draw some distant mountains with parallax effect
        g.setColor(new Color(100, 120, 150, 150)); // Distant blue-ish mountains

        int mountainHeight = 200;
        int mountainWidth = 400;

        for (int i = 0; i < mapWidth * tileWidth / 300; i++) {
            int mountainX = i * 300 - (cameraX / 3); // Parallax effect: mountains move slower

            // Create a triangular mountain
            int[] xPoints = {
                    mountainX,
                    mountainX + mountainWidth/2,
                    mountainX + mountainWidth
            };
            int[] yPoints = {
                    400,
                    400 - mountainHeight,
                    400
            };

            g.fillPolygon(xPoints, yPoints, 3);
        }
    }

    private void drawGroundPlatform(Graphics g, Platform platform) {
        // Top grass part
        g.setColor(new Color(76, 153, 0)); // Grass green
        g.fillRect(
                platform.getX() - cameraX,
                platform.getY() - cameraY,
                platform.getWidth(),
                10
        );

        // Dirt part
        g.setColor(new Color(139, 69, 19)); // Brown
        g.fillRect(
                platform.getX() - cameraX,
                platform.getY() - cameraY + 10,
                platform.getWidth(),
                platform.getHeight() - 10
        );

        // Add some texture to the dirt
        g.setColor(new Color(101, 67, 33, 100)); // Darker brown, semi-transparent
        for (int i = 0; i < platform.getWidth(); i += 16) {
            if (Math.random() > 0.5) {
                g.fillOval(
                        platform.getX() - cameraX + i,
                        platform.getY() - cameraY + 15,
                        10,
                        8
                );
            }
        }
    }

    private void drawBush(Graphics g, int x, int y, int width, int height) {
        // Draw a bush using multiple overlapping ovals of different green shades
        g.setColor(new Color(0, 100, 0)); // Dark green
        g.fillOval(x, y, width, height);

        g.setColor(new Color(0, 120, 0)); // Medium green
        g.fillOval(x + width/6, y - height/4, width/2, height);

        g.setColor(new Color(0, 150, 0)); // Light green
        g.fillOval(x + width/3, y, width/2, height/2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameUI.isGameOver() || gameUI.isLevelCompleted()) {
            return;  // Stop game logic if game is over or level completed
        }

        // Update enemies
        for (Enemy enemy : enemies) {
            enemy.update();
        }

        // Update coins
        for (Coin coin : coins) {
            if (!coin.isCollected()) {
                coin.update();
            }
        }

        // Update player
        player.update();

        // Handle collisions
        CollisionManager.handlePlayerPlatformCollisions(player, platforms);
        CollisionManager.handlePlayerEnemyCollisions(player, enemies);
        CollisionManager.handleMapBounds(player, mapWidth, mapHeight, tileWidth, tileHeight);

        // Handle coin collisions
        handleCoinCollisions();

        // Check if level is completed
        if (CollisionManager.isLevelCompleted(player, mapWidth, tileWidth)) {
            gameUI.setLevelCompleted(true);
        }

        // Check if player died
        if (player.getHealth() <= 0) {
            gameUI.setGameOver(true);
        }

        // Update camera to follow player
        updateCamera();

        repaint();
    }

    private void handleCoinCollisions() {
        // Check if player has collected any coins
        for (Coin coin : coins) {
            if (!coin.isCollected() && player.getBounds().intersects(coin.getBounds())) {
                coin.collect();
                // Update the coin count in the GameUI instead of using player.addScore()
                gameUI.addCoin();
                // You could also play a sound effect here
            }
        }
    }

    private void updateCamera() {
        // Center the camera on the player
        int screenWidth = getWidth();
        int screenHeight = getHeight();

        cameraX = player.getX() - screenWidth / 2 + player.getWidth() / 2;
        cameraY = player.getY() - screenHeight / 2 + player.getHeight() / 2;

        // Keep camera within map bounds
        int mapPixelWidth = mapWidth * tileWidth;
        int mapPixelHeight = mapHeight * tileHeight;

        if (cameraX < 0) cameraX = 0;
        if (cameraY < 0) cameraY = 0;
        if (cameraX > mapPixelWidth - screenWidth) cameraX = mapPixelWidth - screenWidth;
        if (cameraY > mapPixelHeight - screenHeight) cameraY = mapPixelHeight - screenHeight;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameUI.isGameOver()) {
            if (e.getKeyCode() == KeyEvent.VK_R) {
                restartLevel();
            }
            return;
        }

        if (gameUI.isLevelCompleted()) {
            if (e.getKeyCode() == KeyEvent.VK_N) {
                nextLevel();
            }
            return;
        }

        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                player.moveLeft();
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                player.moveRight();
                break;
            case KeyEvent.VK_SPACE:
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                player.jump();
                break;
            case KeyEvent.VK_ESCAPE:
                timer.stop();
                break;
            case KeyEvent.VK_R:
                restartLevel();
                break;
        }
    }

    private void restartLevel() {
        // Reset player
        player.reset();

        // Reset game state
        gameUI.setGameOver(false);
        gameUI.setLevelCompleted(false);

        // Reload level
        createLevelFromASCII();

        // Reset camera
        cameraX = 0;
        cameraY = 0;

        // Restart timer if needed
        if (!timer.isRunning()) {
            timer.start();
        }
    }

    private void nextLevel() {
        // Stop current level timer
        stopTimer();

        // Get parent container (should be JFrame)
        Container parent = getParent();
        if (parent instanceof JFrame) {
            JFrame frame = (JFrame) parent;

            // Create and switch to Level2
            Level2 level2 = new Level2();
            frame.setContentPane(level2);

            // Add escape key handler
            level2.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                        level2.stopTimer();
                        // Create a new Menu instance or call a method to show the menu
                        // This depends on how your Menu class is structured
                    }
                }
            });

            // Request focus and refresh the display
            level2.requestFocusInWindow();
            frame.revalidate();
            frame.repaint();
        } else {
            // Fallback if we can't find the parent frame
            restartLevel();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                if (player.getVelocityX() < 0) player.stopMoving();
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                if (player.getVelocityX() > 0) player.stopMoving();
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used but required by KeyListener interface
    }

    public void stopTimer() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }
}