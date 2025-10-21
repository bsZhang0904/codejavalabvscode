public class Car {
    private double x;        // 当前X坐标
    private double y;        // Y坐标（固定）
    private double speed;    // 当前速度
    private double maxSpeed; // 最大速度（由滑块控制）
    private double width = 60;
    private double height = 30;

    public Car(double x, double y) {
        this.x = x;
        this.y = y;
        this.speed = 0;
        this.maxSpeed = 10;
    }

    // 更新位置
    public void move() {
        x += speed;
        if (x > 600)  // 赛道边界（简单循环）
            x = -width;
    }

    // 绘制小车
    public void draw(javafx.scene.canvas.GraphicsContext gc) {
        gc.setFill(javafx.scene.paint.Color.BLUE);
        gc.fillRect(x, y, width, height);
        gc.setFill(javafx.scene.paint.Color.BLACK);
        gc.fillOval(x + 5, y + height, 10, 10);
        gc.fillOval(x + width - 15, y + height, 10, 10);
    }

    // Getter & Setter
    public void setSpeed(double speed) {
        this.speed = Math.min(speed, maxSpeed);
    }
    public double getSpeed() { return speed; }
    public void setMaxSpeed(double maxSpeed) { this.maxSpeed = maxSpeed; }
}

