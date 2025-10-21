// SportsCar：加速度高、最高速高
public class SportsCar extends Car {
    public SportsCar(String name, double y) { super(name, y); }
    @Override public double getAcceleration() { return 25; }
    @Override public double getMaxSpeed() { return 300; }
}