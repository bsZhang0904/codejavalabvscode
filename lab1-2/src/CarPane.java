import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class CarPane extends Pane {
    private RaceManager manager;
    private Canvas canvas;
    private AnimationTimer timer;

    public CarPane(RaceManager manager) {
        this.manager = manager;
        canvas = new Canvas(900, 400);
        getChildren().add(canvas);

        timer = new AnimationTimer() {
            private long last = 0;
            @Override
            public void handle(long now) {
                if (last == 0) { last = now; return; }
                double dt = (now - last) / 1e9; // 秒
                manager.update(dt);
                draw();
                last = now;
            }
        };
    }

    private void draw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.LIGHTGRAY);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // 绘制终点线
        gc.setStroke(Color.RED);
        gc.strokeLine(800, 0, 800, 400);

        // 绘制每辆车
        Color[] colors = {Color.BLUE, Color.GREEN, Color.ORANGE};
        int i = 0;
        for (Car c : manager.getCars()) {
            gc.setFill(colors[i++ % colors.length]);
            gc.fillRect(c.getX(), c.getY(), 60, 30);
            gc.setFill(Color.BLACK);
            gc.fillText(c.getName(), c.getX(), c.getY() - 5);
        }
    }

    public void start() { timer.start(); }
    public void stop() { timer.stop(); }
    public void reset() { manager.reset(); draw(); }
}
