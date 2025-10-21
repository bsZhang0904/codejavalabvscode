import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class RacingCarApp extends Application {
    @Override
    public void start(Stage stage) {
        RaceManager manager = new RaceManager();
        manager.addCar(new SportsCar("Porsche", 80));
        manager.addCar(new Truck("Da Yun", 160));
        manager.addCar(new ElectricCar("Tesla", 240));

        CarPane pane = new CarPane(manager);

        Button startBtn = new Button("Start");
        Button stopBtn = new Button("Stop");
        Button resetBtn = new Button("Reset");

        startBtn.setOnAction(e -> pane.start());
        stopBtn.setOnAction(e -> pane.stop());
        resetBtn.setOnAction(e -> pane.reset());

        HBox controls = new HBox(15, startBtn, stopBtn, resetBtn);
        controls.setStyle("-fx-padding: 10; -fx-alignment: center;");

        BorderPane root = new BorderPane();
        root.setCenter(pane);
        root.setBottom(controls);

        Scene scene = new Scene(root, 900, 500);
        stage.setTitle("Racing Car Competition (JavaFX)");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
