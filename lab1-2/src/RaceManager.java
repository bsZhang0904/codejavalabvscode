import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class RaceManager {
    private List<Car> cars = new ArrayList<>();
    private double trackLength = 800; // 赛道长度
    private double time = 0;
    private boolean raceFinished = false;

    public RaceManager() {}

    public void addCar(Car car) { cars.add(car); }

    public void update(double dt) {
        if (raceFinished) return;

        time += dt;
        boolean allFinished = true;

        for (Car c : cars) {
            c.move(dt, trackLength);
            if (c.isFinished() && c.getFinishTime() == 0)
                c.setFinishTime(time);
            if (!c.isFinished()) allFinished = false;
        }

        if (allFinished) {
            raceFinished = true;
            saveResults();
        }
    }

    public void reset() {
        for (Car c : cars) c.reset();
        time = 0;
        raceFinished = false;
    }

    public List<Car> getCars() { return cars; }

    // 保存比赛结果到 CSV
    public void saveResults() {
        cars.sort(Comparator.comparingDouble(Car::getFinishTime));

        try (FileWriter fw = new FileWriter("race_result.csv")) {
            fw.write("Rank,CarName,FinishTime(s)\n");
            int rank = 1;
            for (Car c : cars) {
                fw.write(rank++ + "," + c.getName() + "," + String.format("%.2f", c.getFinishTime()) + "\n");
            }
            System.out.println("比赛结果已保存到 race_result.csv");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
