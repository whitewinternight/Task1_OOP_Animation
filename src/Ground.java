import java.awt.Color;
import java.awt.Graphics2D;

public class Ground extends SceneObject {
    private final int width;
    private final int top;
    private final int bottom;
    private final Color color;

    public Ground(int width, int top, int bottom, Color color) {
        super(0, top);
        this.width = width;
        this.top = top;
        this.bottom = bottom;
        this.color = color;
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(color);
        g.fillRect(0, top, width, bottom - top);
    }
}
