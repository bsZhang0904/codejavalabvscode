public abstract class Car {
    protected String name;
    protected double x, y;
    protected double speed;
    protected double maxSpeed;
    protected double acceleration;
    protected boolean finished = false;
    protected double finishTime = 0;

    public Car(String name, double y) {
        this.name = name;
        this.y = y;
        this.x = 0;
        this.speed = 0;
    }

    public abstract double getAcceleration();  // 各类型不同
    public abstract double getMaxSpeed();

    public void move(double dt, double trackLength) {
        if (finished) return;

        // 更新速度和位置
        speed += getAcceleration() * dt;
        if (speed > getMaxSpeed()) speed = getMaxSpeed();
        x += speed * dt;

        // 判断是否完成
        if (x >= trackLength) {
            x = trackLength;
            finished = true;
        }
    }

    public void reset() {
        x = 0;
        speed = 0;
        finished = false;
        finishTime = 0;
    }

    // Getters
    public double getX() { return x; }
    public double getY() { return y; }
    public boolean isFinished() { return finished; }
    public String getName() { return name; }
    public double getFinishTime() { return finishTime; }
    public void setFinishTime(double t) { this.finishTime = t; }
}

