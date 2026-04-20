import java.awt.*;

public class Coin {
    private int x;
    private int y;
    private int width = 20;
    private int height = 20;
    private boolean collected = false;
    private float animationOffset = 0;
    private float animationSpeed = 0.1f;
    
    public Coin(int x, int y) {
        this.x = x;
        // Position coins at a lower height
        this.y = y - 25; // Add an offset to position coins lower
    }
    
    public void update() {
        if (!collected) {
            // Simple floating animation
            animationOffset += animationSpeed;
            if (animationOffset > Math.PI * 2) {
                animationOffset = 0;
            }
        }
    }
    
    public void draw(Graphics g, int cameraX, int cameraY) {
        if (collected) return;
        
        // Calculate a small vertical offset for floating animation
        int yOffset = (int)(Math.sin(animationOffset) * 3);
        
        // Draw a golden coin
        Graphics2D g2d = (Graphics2D) g;
        
        // Outer circle (gold)
        g2d.setColor(new Color(255, 215, 0)); // Gold
        g2d.fillOval(x - cameraX, y - cameraY + yOffset, width, height);
        
        // Inner circle (slightly darker gold)
        g2d.setColor(new Color(218, 165, 32)); // Darker gold
        g2d.fillOval(x - cameraX + 4, y - cameraY + 4 + yOffset, width - 8, height - 8);
        
        // Highlight
        g2d.setColor(new Color(255, 255, 200));
        g2d.fillOval(x - cameraX + 5, y - cameraY + 5 + yOffset, 4, 4);
    }
    
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
    
    public void collect() {
        this.collected = true;
    }
    
    public boolean isCollected() {
        return collected;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
}
