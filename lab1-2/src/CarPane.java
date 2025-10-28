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
                last = now;//用来计算帧率时间差和状态更新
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
        
        // 绘制赛道间隔线
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);
        
        // 根据车辆的实际Y坐标绘制间隔线
        java.util.List<Car> cars = manager.getCars();
        if (!cars.isEmpty()) {
            // 为每辆车绘制赛道边界线
            for (Car car : cars) {
                // 在每辆车的上方和下方绘制间隔线
                double carY = car.getY();
                // 上方间隔线
                gc.strokeLine(0, carY - 20, 800, carY - 20);
                // 下方间隔线
                gc.strokeLine(0, carY + 40, 800, carY + 40);
            }
        }

        // 绘制每辆车
        Color[] colors = {Color.BLUE, Color.GREEN, Color.ORANGE};
        int i = 0;
        for (Car c : cars) {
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
