import java.awt.Color;
import java.awt.Graphics2D;

public class Car extends SceneObject {
    private final int speed;
    private final int worldWidth;

    private final Color color;
    private final double scale;
    private int wobble;

    public Car(int x, int y, Color color, double scale, int speed, int worldWidth) {
        super(x, y);
        this.color = color;
        this.scale = scale;
        this.speed = speed;
        this.worldWidth = worldWidth;
    }

    @Override
    public void update() {
        x += speed;
        wobble++;
        if (x > worldWidth) {
            x = -250;
        }
        if (x < -250) {
            x = worldWidth;
        }
    }

    @Override
    public void draw(Graphics2D g) {
        int len = (int) (170 * scale);
        int h = (int) (42 * scale);
        int r = (int) (16 * scale);
        int bounce = (int) (2 * Math.sin(wobble * 0.3));
        int base = y - r + bounce;

        g.setColor(color);
        g.fillRoundRect(x, base - h, len, h, 30, 30);

        int cabW = len / 2;
        int cabH = (int) (34 * scale);
        g.setColor(color.darker());
        g.fillRoundRect(x + len / 4, base - h - cabH + 8, cabW, cabH, 20, 20);

        g.setColor(new Color(0xCFE8F7));
        g.fillRect(x + len / 4 + 10, base - h - cabH + 16, cabW / 2 - 16, cabH - 20);
        g.fillRect(x + len / 2 + 8, base - h - cabH + 16, cabW / 2 - 16, cabH - 20);

        g.setColor(new Color(0xFFF176));
        g.fillOval(x + len - 13, base - h + 3, 10, 10);

        int[] wheels = {x + len / 5, x + 3 * len / 5};
        for (int wx : wheels) {
            g.setColor(new Color(0x212121));
            g.fillOval(wx - r, base - r, 2 * r, 2 * r);
            g.setColor(new Color(0x9E9E9E));
            g.fillOval(wx - r / 2, base - r - r / 2, r, r);
            g.setColor(new Color(0x212121));
            int spoke = (wobble * speed) % 360;
            g.drawLine(wx, base - r,
                    wx + (int) (Math.cos(Math.toRadians(spoke)) * r / 2),
                    base - r + (int) (Math.sin(Math.toRadians(spoke)) * r / 2));
        }
    }
}
