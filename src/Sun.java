import java.awt.Color;
import java.awt.Graphics2D;

public class Sun extends SceneObject {
    private static final int RADIUS = 38;
    private static final int RAYS = 12;

    private double spin;

    public Sun(int x, int y) {
        super(x, y);
    }

    @Override
    public void update() {
        spin += 0.01;
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(new Color(0xFFD54F));
        for (int i = 0; i < RAYS; i++) {
            double angle = spin + 2 * Math.PI * i / RAYS;
            g.drawLine((int) (x + Math.cos(angle) * (RADIUS + 4)),
                    (int) (y + Math.sin(angle) * (RADIUS + 4)),
                    (int) (x + Math.cos(angle) * (RADIUS + 18)),
                    (int) (y + Math.sin(angle) * (RADIUS + 18)));
        }
        g.fillOval(x - RADIUS, y - RADIUS, 2 * RADIUS, 2 * RADIUS);
    }
}
