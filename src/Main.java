import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int FPS = 60;

    private final Scene scene = new Scene();

    public Main() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        fillScene();
        new Timer(1000 / FPS, this).start();
    }

    private void fillScene() {
        scene.add(new Sky(WIDTH, HEIGHT));
        scene.add(new Sun(690, 90));
        scene.add(new Cloud(140, 90, 1.0, WIDTH));
        scene.add(new Cloud(420, 60, 0.7, WIDTH));
        scene.add(new Cloud(600, 150, 1.2, WIDTH));

        // Земля: трава над дорогой
        scene.add(new Ground(WIDTH, 450, 470, new Color(0x8BC34A)));
        // Дорога
        scene.add(new Road(WIDTH, 470, 555));
        // Земля: трава под дорогой
        scene.add(new Ground(WIDTH, 555, 580, new Color(0x8BC34A)));

        scene.add(new Car(520, 505, new Color(0xE74C3C), 1.0, 4, WIDTH));
        scene.add(new Car(150, 540, new Color(0x2E86C1), 0.6, 3, WIDTH));
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        scene.update();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        scene.render(g2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Анимированная дорога");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new Main());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
