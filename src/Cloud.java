import java.awt.Color;
import java.awt.Graphics2D;

public class Cloud extends SceneObject {
    private static final int SPEED = 1;

    private final int size;
    private final int worldWidth;

    public Cloud(int x, int y, double scale, int worldWidth) {
        super(x, y);
        this.size = (int) (150 * scale);
        this.worldWidth = worldWidth;
    }

    @Override
    public void update() {
        x += SPEED;
        if (x > worldWidth) {
            x = -size;
        }
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.fillOval(x, y, size, 40);
        g.fillOval(x, y + 10, size / 2, 30);
        g.fillOval(x + size / 2, y + 12, size / 2, 28);
    }
}
