import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ColorMixer extends Application {
    @Override
    public void start(Stage primaryStage) {
        double r = 0.2;
        double g = 0.5;
        double b = 0.8;

        Rectangle colorRect = new Rectangle(200, 200);
        colorRect.setFill(new Color(r, g, b, 1.0));

        Text rLabel = new Text(String.format("R: %.2f", r));
        Text gLabel = new Text(String.format("G: %.2f", g));
        Text bLabel = new Text(String.format("B: %.2f", b));

        String hex = String.format("#%02X%02X%02X",
                (int)(r * 255), (int)(g * 255), (int)(b * 255));
        Text hexLabel = new Text(hex);
        hexLabel.setFont(Font.font("System", FontWeight.BOLD, 14));

        VBox vbox = new VBox(8, colorRect, rLabel, gLabel, bLabel, hexLabel);
        vbox.setStyle("-fx-padding: 20;");
        vbox.setAlignment(javafx.geometry.Pos.CENTER);

        Scene scene = new Scene(vbox);
        primaryStage.setTitle("Color Mixer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}