// ElectricCar：中等加速，稍高最高速
public class ElectricCar extends Car {
    public ElectricCar(String name, double y) { super(name, y); }
    @Override public double getAcceleration() { return 18; }
    @Override public double getMaxSpeed() { return 220; }
}
