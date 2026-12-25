import java.awt.Graphics2D;

public abstract class SceneObject {
    protected int x;
    protected final int y;

    public SceneObject(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
    }

    public abstract void draw(Graphics2D g);
}
