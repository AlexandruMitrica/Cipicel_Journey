import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Player {
    // Player position and dimensions
    private int x = 100;
    private int y = 500;
    private int width = 64;
    private int height = 64;
    private int visualWidth = 150;
    private int visualHeight = 150;
    
    // Player movement
    private int velocityX = 0;
    private int velocityY = 0;
    private boolean isJumping = false;
    private boolean isFacingRight = true;
    private final int GRAVITY = 1;
    private final int JUMP_FORCE = -15;
    private final int MOVE_SPEED = 5;
    
    // Player state
    private int health = 3;
    private boolean invulnerable = false;
    private int invulnerabilityTimer = 0;
    private String state = "idle";
    
    // Player animations
    private BufferedImage idleImage;
    private BufferedImage runImage;
    private BufferedImage deathImage;
    private int animationFrame = 0;
    private int animationDelay = 5;
    private int animationTick = 0;
    
    public Player() {
        loadImages();
    }
    
    private void loadImages() {
        try {
            idleImage = ImageIO.read(new File("E:\\Java\\Cipicel's Journey\\assets\\images\\player.idle.png"));
            runImage = ImageIO.read(new File("E:\\Java\\Cipicel's Journey\\assets\\images\\player.run.png"));
            deathImage = ImageIO.read(new File("E:\\Java\\Cipicel's Journey\\assets\\images\\player.death.png"));
            System.out.println("Player images loaded successfully");
        } catch (IOException e) {
            System.err.println("Failed to load player images: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void update() {
        // Update player state based on movement
        if (velocityX > 0) {
            state = "run";
            isFacingRight = true;
        } else if (velocityX < 0) {
            state = "run";
            isFacingRight = false;
        } else {
            state = "idle";
        }
        
        // Handle animation timing
        animationTick++;
        if (animationTick >= animationDelay) {
            animationTick = 0;
            animationFrame++;
            if (animationFrame >= 8) {
                animationFrame = 0;
            }
        }
        
        // Update invulnerability timer
        if (invulnerable) {
            invulnerabilityTimer--;
            if (invulnerabilityTimer <= 0) {
                invulnerable = false;
            }
        }
        
        // Apply gravity
        velocityY += GRAVITY;
        
        // Update player position
        x += velocityX;
        y += velocityY;
    }
    
    public void draw(Graphics g, int cameraX, int cameraY) {
        if (idleImage == null || runImage == null || deathImage == null) {
            // Fallback if images aren't loaded
            g.setColor(Color.RED);
            g.fillRect(x - cameraX, y - cameraY, width, height);
            return;
        }
        
        // If player is invulnerable, flash the player
        if (invulnerable && (invulnerabilityTimer / 5) % 2 == 0) {
            return;  // Skip drawing to create flashing effect
        }
        
        // Determine which image to use based on player state
        BufferedImage currentImage;
        switch (state) {
            case "run":
                currentImage = runImage;
                break;
            case "death":
                currentImage = deathImage;
                break;
            case "idle":
            default:
                currentImage = idleImage;
                break;
        }
        
        // Calculate the source rectangle for the current animation frame
        int frameWidth = currentImage.getWidth();
        int frameHeight = currentImage.getHeight();
        
        // Calculate the visual position with camera offset
        int visualX = x - (visualWidth - width) / 2 - cameraX;
        int visualY = y - (visualHeight - height) - cameraY;
        
        // Draw the player image (flipped horizontally if facing left)
        if (isFacingRight) {
            g.drawImage(currentImage, visualX, visualY, visualX + visualWidth, visualY + visualHeight,
                    0, 0, frameWidth, frameHeight, null);
        } else {
            g.drawImage(currentImage, visualX + visualWidth, visualY, visualX, visualY + visualHeight,
                    0, 0, frameWidth, frameHeight, null);
        }
        
        // Debug: Draw collision box
        if (Boolean.getBoolean("debug.showCollision")) {
            g.setColor(new Color(255, 0, 0, 100));
            g.drawRect(x - cameraX, y - cameraY, width, height);
        }
    }
    
    public void moveLeft() {
        velocityX = -MOVE_SPEED;
    }
    
    public void moveRight() {
        velocityX = MOVE_SPEED;
    }
    
    public void stopMoving() {
        velocityX = 0;
    }
    
    public void jump() {
        if (!isJumping) {
            velocityY = JUMP_FORCE;
            isJumping = true;
        }
    }
    
    public void takeDamage(Enemy enemy) {
        if (!invulnerable) {
            health--;
            
            // Make player invulnerable for a short time
            invulnerable = true;
            invulnerabilityTimer = 60;  // About 1 second at 60 FPS
            
            // Knock back player
            velocityY = JUMP_FORCE / 2;
            velocityX = (x < enemy.getX()) ? -10 : 10;
        }
    }
    
    public void land() {
        velocityY = 0;
        isJumping = false;
    }
    
    public void stompEnemy() {
        velocityY = JUMP_FORCE / 2;
    }
    
    public void reset() {
        x = 100;
        y = 500;
        velocityX = 0;
        velocityY = 0;
        health = 3;
        state = "idle";
        isJumping = false;
        invulnerable = false;
        isFacingRight = true;
    }
    
    // Getters and setters
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    
    public int getVelocityX() { return velocityX; }
    public void setVelocityX(int velocityX) { this.velocityX = velocityX; }
    
    public int getVelocityY() { return velocityY; }
    public void setVelocityY(int velocityY) { this.velocityY = velocityY; }
    
    public boolean isJumping() { return isJumping; }
    public void setJumping(boolean jumping) { isJumping = jumping; }
    
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }
    
    public boolean isInvulnerable() { return invulnerable; }
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void addScore(int points) {
    // Inform the GameUI about the collected coin
    if (points == 100) {  // If it's a coin collection (100 points)
        // We need a reference to the GameUI, which we'll add in a moment
    }
}
}