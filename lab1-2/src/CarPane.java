import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class CarPane extends Pane {
    private Car car;
    private Canvas canvas;
    private AnimationTimer timer;

    public CarPane() {
        car = new Car(0, 100);
        canvas = new Canvas(600, 200);
        getChildren().add(canvas);

        // 动画循环
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
                draw();
            }
        };
    }

    private void update() {
        car.move();
    }

    private void draw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.LIGHTGRAY);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        car.draw(gc);
    }

    public void start() { timer.start(); }
    public void stop() { timer.stop(); }
    public void setSpeed(double speed) { car.setSpeed(speed / 10.0); }
}
