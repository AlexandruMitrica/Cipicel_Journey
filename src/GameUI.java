import java.awt.*;
import javax.swing.*;

public class GameUI {
    private Player player;
    private boolean gameOver = false;
    private boolean levelCompleted = false;
    private int coinCount = 0;
    
    public GameUI(Player player) {
        this.player = player;
    }
    
    public void draw(Graphics g, JPanel panel) {
        // Draw health UI
        drawHealthUI(g);
        
        // Draw coin counter
        drawCoinCounter(g, panel);
        
        // Draw game over or level complete message
        if (gameOver) {
            drawGameOver(g, panel);
        } else if (levelCompleted) {
            drawLevelComplete(g, panel);
        }
    }
    
    private void drawHealthUI(Graphics g) {
        // Set up font and colors
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(20, 20, 200, 60);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        
        // Draw health
        g.drawString("Health: ", 30, 50);
        for (int i = 0; i < player.getHealth(); i++) {
            g.setColor(Color.RED);
            g.fillOval(120 + i * 30, 40, 20, 20);
            g.setColor(Color.WHITE);
            g.drawOval(120 + i * 30, 40, 20, 20);
        }
    }
    
    private void drawCoinCounter(Graphics g, JPanel panel) {
        // Calculate position for top right corner
        int panelWidth = panel.getWidth();
        
        // Set up font and colors
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(panelWidth - 220, 20, 200, 60);
        
        g.setColor(Color.YELLOW);
        g.fillOval(panelWidth - 200, 40, 20, 20);
        g.setColor(Color.ORANGE);
        g.drawOval(panelWidth - 200, 40, 20, 20);
        
        // Draw coin count
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("× " + coinCount, panelWidth - 170, 55);
    }
    
    private void drawGameOver(Graphics g, JPanel panel) {
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, panel.getWidth(), panel.getHeight());
        
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        String message = "GAME OVER";
        int messageWidth = g.getFontMetrics().stringWidth(message);
        g.drawString(message, panel.getWidth()/2 - messageWidth/2, panel.getHeight()/2);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 30));
        String restartMsg = "Press R to restart";
        int restartWidth = g.getFontMetrics().stringWidth(restartMsg);
        g.drawString(restartMsg, panel.getWidth()/2 - restartWidth/2, panel.getHeight()/2 + 50);
    }
    
    private void drawLevelComplete(Graphics g, JPanel panel) {
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, panel.getWidth(), panel.getHeight());
        
        g.setColor(Color.GREEN);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        String message = "LEVEL COMPLETE!";
        int messageWidth = g.getFontMetrics().stringWidth(message);
        g.drawString(message, panel.getWidth()/2 - messageWidth/2, panel.getHeight()/2);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 30));
        String nextMsg = "Press N for next level";
        int nextWidth = g.getFontMetrics().stringWidth(nextMsg);
        g.drawString(nextMsg, panel.getWidth()/2 - nextWidth/2, panel.getHeight()/2 + 50);
        
        // Show final coin count
        g.setColor(Color.YELLOW);
        String coinMsg = "Coins collected: " + coinCount;
        int coinWidth = g.getFontMetrics().stringWidth(coinMsg);
        g.drawString(coinMsg, panel.getWidth()/2 - coinWidth/2, panel.getHeight()/2 + 100);
    }
    
    public void addCoin() {
        coinCount++;
    }
    
    public int getCoinCount() {
        return coinCount;
    }
    
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
    
    public void setLevelCompleted(boolean levelCompleted) {
        this.levelCompleted = levelCompleted;
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public boolean isLevelCompleted() {
        return levelCompleted;
    }

    public void resetCoinCount() {
        this.coinCount = 0;
    }
}