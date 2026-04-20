import java.awt.Rectangle;
import java.util.List;

public class CollisionManager {
    
    public static boolean checkPlayerPlatformCollision(Player player, Platform platform) {
        Rectangle playerBounds = player.getBounds();
        Rectangle platformBounds = new Rectangle(
            platform.getX(), platform.getY(), 
            platform.getWidth(), platform.getHeight()
        );
        
        return playerBounds.intersects(platformBounds);
    }
    
    public static void handlePlayerPlatformCollisions(Player player, List<Platform> platforms) {
        for (Platform platform : platforms) {
            if (checkPlayerPlatformCollision(player, platform)) {
                // If player is falling onto the platform
                if (player.getVelocityY() > 0) {
                    player.setY(platform.getY() - player.getHeight());
                    player.land();
                }
            }
        }
    }
    
    public static void handlePlayerEnemyCollisions(Player player, List<Enemy> enemies) {
        if (player.isInvulnerable()) {
            return;  // Skip enemy collision when invulnerable
        }
        
        Rectangle playerBounds = player.getBounds();
        
        for (int i = enemies.size() - 1; i >= 0; i--) {
            Enemy enemy = enemies.get(i);
            if (playerBounds.intersects(enemy.getBounds())) {
                // Player is above the enemy (stomp)
                if (player.getVelocityY() > 0 && 
                    player.getY() + player.getHeight() < enemy.getY() + enemy.getHeight() / 2) {
                    // Remove enemy
                    enemies.remove(i);
                    // Bounce player
                    player.stompEnemy();
                    break;
                } else {
                    // Player takes damage
                    player.takeDamage(enemy);
                    
                    // Check if player died
                    if (player.getHealth() <= 0) {
                        player.setState("death");
                        return;
                    }
                    break;
                }
            }
        }
    }
    
    public static void handleMapBounds(Player player, int mapWidth, int mapHeight, int tileWidth, int tileHeight) {
        int mapPixelWidth = mapWidth * tileWidth;
        int mapPixelHeight = mapHeight * tileHeight;
        
        if (player.getX() < 0) player.setX(0);
        if (player.getX() > mapPixelWidth - player.getWidth()) {
            player.setX(mapPixelWidth - player.getWidth());
        }
        
        // Check if player fell off the map
        if (player.getY() > mapPixelHeight) {
            player.setHealth(0);
        }
    }
    
    public static boolean isLevelCompleted(Player player, int mapWidth, int tileWidth) {
        int mapPixelWidth = mapWidth * tileWidth;
        return player.getX() > mapPixelWidth - player.getWidth() * 2;
    }
}