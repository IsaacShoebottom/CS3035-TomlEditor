package ca.unb.cs3035.project;

import com.electronwill.nightconfig.core.CommentedConfig;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import jfxtras.scene.control.LocalDateTimeTextField;
import jfxtras.scene.control.LocalTimeTextField;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Map;

public class ConfigController {
    //TODO: Add a way to add new config values outside of text mode view (probably not going to get done before deadline)

    public void init() {
        ////Initialize the model to make opening new file work
        AppMain.configModel.init();
        //Change the mode to config
        AppMain.appModel.mode = AppModel.Mode.CONFIG;
        //Clear the content view
        AppMain.appView.content.getChildren().clear();
        //Get the config from the model
        AppMain.configView.configList = createConfigSection(AppMain.configModel.configTree, 0);
        //Add the add config controls and config view to the content view

        /* Add button unfinished
        AppMain.appView.content.setSpacing(5);
        AppMain.appView.content.getChildren().add(AppMain.configView.addConfigEntry);
        AppMain.appView.content.getChildren().add(AppMain.configView.separator);
         */
        AppMain.appView.content.getChildren().add(AppMain.configView.configList);

    }

    public VBox createConfigSection(Map<String, Object> map, int depth) {
        //Vbox for the section
        VBox configSection = new VBox();
        //Set the spacing and alignment
        configSection.setSpacing(5);
        configSection.setAlignment(Pos.CENTER);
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
                configEntry.setSpacing(5);
                configEntry.getChildren().add(key);
                createUniqueControls(configEntry, entry);
                titleBox.getChildren().add(configEntry);
                configSection.getChildren().add(titleBox);
            }
        }
        return configSection;
    }

    public void createUniqueControls(HBox configEntry, Map.Entry<String, Object> entry) {
        //Case for when the value is a Boolean
        if (entry.getValue() instanceof Boolean) {
            CheckBox checkBox = new CheckBox();
            checkBox.setSelected((Boolean) entry.getValue());
            checkBox.selectedProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue));
            configEntry.getChildren().add(checkBox);
        }
        // Case for when the value is an integer
        else if (entry.getValue() instanceof Integer) {
            Spinner<Integer> spinner = new Spinner<>(Integer.MIN_VALUE, Integer.MAX_VALUE, (Integer) entry.getValue());
            spinner.setEditable(true);
            spinner.valueProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue));
            configEntry.getChildren().add(spinner);
        }
        //Case for when the value is a long
        else if (entry.getValue() instanceof Long) {
            Spinner<Long> spinner = new Spinner<>(Long.MIN_VALUE, Long.MAX_VALUE, (Long) entry.getValue());
            spinner.setEditable(true);
            spinner.valueProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue));
            configEntry.getChildren().add(spinner);
        }
        //Case for when the value is a double
        else if (entry.getValue() instanceof Double) {
            Spinner<Double> spinner = new Spinner<>(Double.MIN_VALUE, Double.MAX_VALUE, (Double) entry.getValue());
            spinner.setEditable(true);
            spinner.valueProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue));
            configEntry.getChildren().add(spinner);
        }
        //Case for when the value is an OffsetDateTime
        else if (entry.getValue() instanceof OffsetDateTime) {
            LocalDateTimeTextField dateTimePicker = new LocalDateTimeTextField(((OffsetDateTime) entry.getValue()).toLocalDateTime());
            dateTimePicker.localDateTimeProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue.atOffset(((OffsetDateTime) entry.getValue()).getOffset())));
            configEntry.getChildren().add(dateTimePicker);
        }
        //Case for when the value is a Date
        else if (entry.getValue() instanceof LocalDate) {
            DatePicker datePicker = new DatePicker((LocalDate) entry.getValue());
            datePicker.valueProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue));
            configEntry.getChildren().add(datePicker);
        }
        //Case for when the value is a Time
        else if (entry.getValue() instanceof LocalTime) {
            LocalTimeTextField timePicker = new LocalTimeTextField((LocalTime) entry.getValue());
            timePicker.localTimeProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue));
            configEntry.getChildren().add(timePicker);
        }
        //Case for when the value is a Date and Time
        else if (entry.getValue() instanceof LocalDateTime) {
            LocalDateTimeTextField dateTimePicker = new LocalDateTimeTextField((LocalDateTime) entry.getValue());
            HBox.setHgrow(dateTimePicker, javafx.scene.layout.Priority.ALWAYS);
            dateTimePicker.localDateTimeProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue));
            configEntry.getChildren().add(dateTimePicker);
        }
        // Case for when the value is an array
        else if (entry.getValue() instanceof ArrayList) {
            ArrayBox arrayBox = new ArrayBox(entry); //Bad but only way to have array list of multiple types
            configEntry.getChildren().add(arrayBox);
        }
        // Case for when the value is a string or any other data type
        else {
            TextField value = new TextField(entry.getValue().toString());
            value.setCursor(Cursor.TEXT);
            HBox.setHgrow(value, javafx.scene.layout.Priority.ALWAYS);
            value.textProperty().addListener((observable, oldValue, newValue) -> entry.setValue(newValue));
            configEntry.getChildren().add(value);
        }
    }
}
