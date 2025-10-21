import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class RacingCarApp extends Application {
    @Override
    public void start(Stage stage) {
        CarPane carPane = new CarPane();

        // 控制区
        Button startBtn = new Button("Start");
        Button stopBtn = new Button("Stop");
        Slider speedSlider = new Slider(1, 100, 10);
        speedSlider.setShowTickMarks(true);
        speedSlider.setShowTickLabels(true);

        // 事件绑定
        startBtn.setOnAction(e -> carPane.start());
        stopBtn.setOnAction(e -> carPane.stop());
        speedSlider.valueProperty().addListener(
            (obs, oldV, newV) -> carPane.setSpeed(newV.doubleValue())
        );

        HBox controls = new HBox(10, startBtn, stopBtn, speedSlider);
        controls.setStyle("-fx-padding: 10; -fx-alignment: center;");

        BorderPane root = new BorderPane();
        root.setCenter(carPane);
        root.setBottom(controls);

        Scene scene = new Scene(root, 600, 300);
        stage.setTitle("Racing Car Simulation");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
