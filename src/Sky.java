import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;

public class Sky extends SceneObject {
    private final int width;
    private final int height;

    public Sky(int width, int height) {
        super(0, 0);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics2D g) {
        g.setPaint(new GradientPaint(0, 0, new Color(0x8ECDEB),
                0, height, new Color(0xD9F0FA)));
        g.fillRect(0, 0, width, height);
    }
}

