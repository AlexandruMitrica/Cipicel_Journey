import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class BackgroundObject {
    private float x, y;
    private int width, height;
    private BufferedImage sprite;
    private String type;
    private static BufferedImage backgroundImage;
    
    static {
        // Load the background image once for all objects
        try {
            String imagePath = "E:\\Java\\Cipicel's Journey\\assets\\images\\level_bg.png";
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                backgroundImage = ImageIO.read(imageFile);
                System.out.println("Loaded background image successfully");
            }
        } catch (IOException e) {
            System.err.println("Failed to load background image: " + e.getMessage());
        }
    }
    
    public BackgroundObject(String type, float x, float y, int width, int height) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        
        // Load sprite based on type if needed
        try {
            String imagePath = "E:\\Java\\Cipicel's Journey\\assets\\images\\" + type + ".png";
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                sprite = ImageIO.read(imageFile);
                System.out.println("Loaded sprite for " + type);
            }
        } catch (IOException e) {
            System.err.println("Failed to load background object sprite: " + e.getMessage());
        }
    }
    
    public void draw(Graphics g, int cameraX, int cameraY) {
        if (sprite != null) {
            g.drawImage(sprite, (int)x - cameraX, (int)y - cameraY, width, height, null);
        } else {
            // Fallback if sprite couldn't be loaded - simple colored representations
            switch(type) {
                case "tree":
                    drawSimpleTree(g, cameraX, cameraY);
                    break;
                case "bush":
                    drawSimpleBush(g, cameraX, cameraY);
                    break;
                case "cloud":
                    drawSimpleCloud(g, cameraX, cameraY);
                    break;
                case "rock":
                    drawSimpleRock(g, cameraX, cameraY);
                    break;
                default:
                    g.setColor(new Color(0, 100, 0));  // Default color
                    g.fillRect((int)x - cameraX, (int)y - cameraY, width, height);
                    break;
            }
        }
    }
    
    private void drawSimpleTree(Graphics g, int cameraX, int cameraY) {
        // Tree trunk
        g.setColor(new Color(139, 69, 19)); // Brown
        g.fillRect((int)x - cameraX + width/3, (int)y - cameraY + height/2, width/3, height/2);
        
        // Tree foliage
        g.setColor(new Color(0, 100, 0));  // Dark green
        g.fillOval((int)x - cameraX, (int)y - cameraY, width, height/2);
    }
    
    private void drawSimpleBush(Graphics g, int cameraX, int cameraY) {
        // Draw a bush using multiple overlapping ovals of different green shades
        g.setColor(new Color(0, 100, 0)); // Dark green
        g.fillOval((int)x - cameraX, (int)y - cameraY, width, height);
        
        g.setColor(new Color(0, 120, 0)); // Medium green
        g.fillOval((int)x - cameraX + width/6, (int)y - cameraY - height/4, width/2, height);
        
        g.setColor(new Color(0, 150, 0)); // Light green
        g.fillOval((int)x - cameraX + width/3, (int)y - cameraY, width/2, height/2);
    }
    
    private void drawSimpleCloud(Graphics g, int cameraX, int cameraY) {
        g.setColor(new Color(255, 255, 255, 220));
        
        // Draw a fluffy cloud using multiple overlapping ovals
        int cloudPartSize = height;
        g.fillOval((int)x - cameraX, (int)y - cameraY, cloudPartSize, cloudPartSize);
        g.fillOval((int)x - cameraX + width/4, (int)y - cameraY - height/4, cloudPartSize, cloudPartSize);
        g.fillOval((int)x - cameraX + width/2, (int)y - cameraY, cloudPartSize, cloudPartSize);
        g.fillOval((int)x - cameraX + width/4, (int)y - cameraY + height/4, cloudPartSize, cloudPartSize);
        g.fillOval((int)x - cameraX + 3*width/4, (int)y - cameraY, cloudPartSize, cloudPartSize);
    }
    
    private void drawSimpleRock(Graphics g, int cameraX, int cameraY) {
        g.setColor(new Color(100, 100, 100));  // Gray
        g.fillOval((int)x - cameraX, (int)y - cameraY, width, height);
        
        // Add some highlights
        g.setColor(new Color(150, 150, 150));
        g.fillOval((int)x - cameraX + width/4, (int)y - cameraY + height/4, width/3, height/3);
    }
    
    public static BufferedImage getBackgroundImage() {
        return backgroundImage;
    }
    
    public float getX() { return x; }
    public float getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public String getType() { return type; }
}