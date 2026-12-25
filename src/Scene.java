import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

public class Scene {
    private final List<SceneObject> objects = new ArrayList<>();

    public void add(SceneObject object) {
        objects.add(object);
    }

    public void update() {
        for (SceneObject object : objects) {
            object.update();
        }
    }

    public void render(Graphics2D g) {
        for (SceneObject object : objects) {
            object.draw(g);
        }
    }
}

