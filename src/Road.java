import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;

public class Road extends SceneObject {
    private static final int DASH = 40;
    private static final int GAP = 30;

    private final int width;
    private final int top;
    private final int bottom;
    private int offset;

    public Road(int width, int top, int bottom) {
        super(0, top);
        this.width = width;
        this.top = top;
        this.bottom = bottom;
    }

    @Override
    public void update() {
        offset += 8;
        if (offset >= DASH + GAP) {
            offset = 0;
        }
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(new Color(0x555555));
        g.fillRect(0, top, width, bottom - top);

        g.setStroke(new BasicStroke(4, BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_BEVEL,
                0, new float[] {DASH, GAP}, offset));
        g.setColor(Color.WHITE);
        g.drawLine(0, (top + bottom) / 2, width, (top + bottom) / 2);
    }
}

