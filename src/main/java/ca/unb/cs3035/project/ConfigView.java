package ca.unb.cs3035.project;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ConfigView {
    HBox addConfigEntry = new HBox();
    Button add = new Button("Add");
    TextField label = new TextField();
    TextField value = new TextField();
    VBox configList = new VBox();
    Separator separator = new Separator();

    ConfigView() {
        addConfigEntry.getChildren().addAll(add, label, value);
        addConfigEntry.setSpacing(5);

        configList.setAlignment(Pos.CENTER);
        configList.setSpacing(5);
    }
}
