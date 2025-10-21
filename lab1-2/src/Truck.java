// Truck：加速度低、最高速低
public class Truck extends Car {
    public Truck(String name, double y) { super(name, y); }
    @Override public double getAcceleration() { return 10; }
    @Override public double getMaxSpeed() { return 180; }
}