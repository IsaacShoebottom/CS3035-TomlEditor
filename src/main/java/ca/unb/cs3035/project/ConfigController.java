package ca.unb.cs3035.project;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.util.Map;

public class ConfigController {
    //TODO: Add binding from config entries to map
    //TODO: Add data classes for dates, times
    //TODO: Make it so loading a config file automatically loads the config entries

    public void init() {
        //Testing code, just to see if I can load data into the UI
        VBox configView = (VBox) AppMain.mainWindow.getScene().lookup("#configView");
        for (Map.Entry<String, Object> entry : AppMain.configModel.configTree.entrySet()) {
            HBox configEntry = new HBox();
            Text key = new Text(entry.getKey() + ": ");
            TextField value = new TextField(entry.getValue().toString());
            configEntry.getChildren().addAll(key, value);
            configView.getChildren().add(configEntry);
            System.out.println(entry.getKey() + "/" + entry.getValue());
        }
    }
}
