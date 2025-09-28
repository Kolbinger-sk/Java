import javafx.animation.RotateTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.HashMap;
import java.util.Map;

public class RouletteFX extends Application {

    private String playerChoice = null;
    private Map<Integer, String> roulette = new HashMap<>();

    @Override
    public void start(Stage stage) {
        // Roulette Farben setzen
        int[] black = {2, 35, 4, 33, 6, 31, 8, 29, 10, 13, 24, 15, 22, 17, 20, 11, 26, 28};
        for (int n : black) roulette.put(n, "black");
        int[] red = {14, 23, 16, 21, 18, 19, 12, 25, 27, 1, 36, 3, 34, 5, 32, 7, 30, 9};
        for (int n : red) roulette.put(n, "red");
        roulette.put(0, "green");

        Pane root = new Pane();

        // Roulette-Kreis bauen
        double centerX = 250;
        double centerY = 250;
        double radius = 200;
        int fieldCount = 37; // 0–36

        double anglePerField = 360.0 / fieldCount;
        for (int i = 0; i < fieldCount; i++) {
            Arc arc = new Arc(centerX, centerY, radius, radius, i * anglePerField, anglePerField);
            arc.setType(ArcType.ROUND);

            // Farbe setzen
            String color = roulette.getOrDefault(i, "green");
            if (color.equals("red")) arc.setFill(Color.RED);
            else if (color.equals("black")) arc.setFill(Color.BLACK);
            else arc.setFill(Color.GREEN);

            int number = i;
            arc.setOnMouseClicked(e -> {
                playerChoice = String.valueOf(number);
                System.out.println("👉 Spieler wählt: " + playerChoice);
                startSpin(root); // Startet Animation
            });

            root.getChildren().add(arc);
        }

        Scene scene = new Scene(root, 500, 500);
        stage.setScene(scene);
        stage.setTitle("🎲 Roulette in JavaFX");
        stage.show();
    }

    private void startSpin(Pane root) {
        RotateTransition rotate = new RotateTransition(Duration.seconds(3), root);
        rotate.setByAngle(360 * 5); // 5 Umdrehungen
        rotate.setOnFinished(e -> {
            int result = (int) (Math.random() * 37);
            String color = roulette.getOrDefault(result, "green");
            System.out.println("💡 Kugel fällt auf: " + result + " (" + color + ")");

            if (playerChoice != null && playerChoice.equals(String.valueOf(result))) {
                System.out.println("🎉 Richtige Zahl getroffen!");
            } else {
                System.out.println("😢 Leider verloren.");
            }
        });
        rotate.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
