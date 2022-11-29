package ca.unb.cs3035.project;

import com.electronwill.nightconfig.core.CommentedConfig;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.Map;

public class ConfigController {
    //TODO: Add binding from config entries to map
    //TODO: Add data classes for dates, times
    //TODO: Make it so loading a config file automatically loads the config entries

    public void init() {
        VBox configView = (VBox) AppMain.mainWindow.getScene().lookup("#configView");
        configView.getChildren().clear();
        AppMain.configModel.init();
        VBox configEntry = createConfigSection(AppMain.configModel.configTree, 0);
        configView.getChildren().add(configEntry);
    }

    public VBox createConfigSection(Map<String, Object> map, int depth) {
        VBox configSection = new VBox();
        configSection.setSpacing(5);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            VBox titleBox = new VBox();
            int depthCopy = depth;
            depthCopy++;

            titleBox.setPadding(new javafx.geometry.Insets(0, 0, 0, 20 * depth));

            if (entry.getValue() instanceof CommentedConfig subConfig) {
                Label title = new Label(entry.getKey());
                Separator separator = new Separator();
                titleBox.getChildren().addAll(title, separator);
                configSection.getChildren().addAll(titleBox, createConfigSection(subConfig.valueMap(), depthCopy));
            } else {
                HBox configEntry = new HBox();
                Label key = new Label(entry.getKey() + ": ");
                key.setMinWidth(key.getLayoutBounds().getWidth());
                TextField value = new TextField(entry.getValue().toString());
                HBox.setHgrow(value, javafx.scene.layout.Priority.ALWAYS);
                AppMain.configModel.configValues.put(entry.getKey(), value.textProperty());
                key.setLabelFor(value);
                configEntry.getChildren().addAll(key, value);

                //SECTION FOR CHECKING TYPE OF VALUE

                if (entry.getValue() instanceof Boolean) {
                    configEntry.getChildren().add(createUniqueControls((Boolean) entry.getValue()));
                }


                titleBox.getChildren().add(configEntry);
                configSection.getChildren().add(titleBox);
            }
        }
        return configSection;
    }

    //TODO: Change method to take in entry.value and bind/add listener/event to the controls so it reflects the value in the UI
    public HBox createUniqueControls(Boolean data) {
        HBox uniqueControls = new HBox();
        CheckBox checkBox = new CheckBox();
        checkBox.setSelected(data);
        checkBox.setAlignment(javafx.geometry.Pos.CENTER);
        uniqueControls.getChildren().add(checkBox);
        uniqueControls.setSpacing(5);
        return uniqueControls;
    }

    public void writeUItoMap() {
        for (Map.Entry<String, Object> entry : AppMain.configModel.configTree.entrySet()) {
            entry.setValue(AppMain.configModel.configValues.get(entry.getKey()).getValue());
        }
    }
}
