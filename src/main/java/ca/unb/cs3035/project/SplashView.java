package ca.unb.cs3035.project;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.Objects;

public class SplashView {
    FlowPane splashPane = new FlowPane();
    ImageView splashImage;

    SplashView() throws IOException {
        splashImage = new ImageView(new Image(Objects.requireNonNull(getClass().getResourceAsStream("Splash.png"))));
        VBox.setVgrow(splashPane, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(splashPane, javafx.scene.layout.Priority.ALWAYS);
        splashPane.getChildren().add(splashImage);
    }
}
