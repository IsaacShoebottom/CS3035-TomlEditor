package ca.unb.cs3035.project;

import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;

public class TextView {
    TextArea textArea = new TextArea();

    TextView() {
        VBox.setVgrow(textArea, javafx.scene.layout.Priority.ALWAYS);
    }
}
