import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Enemy {
    private float x, y;
    private int width, height;
    private int visualWidth, visualHeight; // Tamaño visual del enemigo
    private float velocityX = 1.5f;
    private BufferedImage sprite;
    private boolean movingRight = true;
    private int patrolStartX, patrolEndX;
    private String type;
    
    public Enemy(String type, float x, float y, int width, int height, int patrolDistance) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.visualWidth = width * 2; // El tamaño visual es el doble del hitbox
        this.visualHeight = height * 3; // El tamaño visual es el doble del hitbox
        this.patrolStartX = (int)x;
        this.patrolEndX = (int)(x + patrolDistance);
        
        // Load enemy sprite based on type
        try {
            String imagePath = "E:\\Java\\Cipicel's Journey\\assets\\images\\enemy.png";
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                sprite = ImageIO.read(imageFile);
            }
        } catch (IOException e) {
            System.err.println("Failed to load enemy sprite: " + e.getMessage());
        }
    }
    
    public void update() {
        // Simple patrol behavior
        x += velocityX;
        
        if (x > patrolEndX) {
            x = patrolEndX;
            velocityX = -velocityX;
            movingRight = false;
        } else if (x < patrolStartX) {
            x = patrolStartX;
            velocityX = -velocityX;
            movingRight = true;
        }
    }
    
    public void draw(Graphics g, int cameraX, int cameraY) {
        if (sprite != null) {
            // Calcula la posición visual con el tamaño más grande
            int visualX = (int)x - (visualWidth - width) / 2;
            int visualY = (int)y - (visualHeight - height);
            
            if (movingRight) {
                g.drawImage(sprite, visualX - cameraX, visualY - cameraY, visualWidth, visualHeight, null);
            } else {
                g.drawImage(sprite, visualX + visualWidth - cameraX, visualY - cameraY, -visualWidth, visualHeight, null);
            }
            
            // Dibuja el hitbox si está en modo debug
            if (Boolean.getBoolean("debug.showCollision")) {
                g.setColor(new Color(255, 0, 0, 100));
                g.drawRect((int)x - cameraX, (int)y - cameraY, width, height);
            }
        } else {
            // Fallback si no se pudo cargar el sprite
            g.setColor(Color.RED);
            g.fillRect((int)x - cameraX, (int)y - cameraY, width, height);
        }
    }
    
    public Rectangle getBounds() {
        return new Rectangle((int)x, (int)y, width, height);
    }
    
    public float getX() { return x; }
    public float getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public String getType() { return type; }
}