package ca.unb.cs3035.project;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Map;

// My custom widget for displaying arrays
public class ArrayBox extends VBox {
    public ArrayBox(Map.Entry<String, Object> entry) {
        super();
        ArrayList<Object> values = (ArrayList<Object>) entry.getValue();
        this.setSpacing(5);

        for (int i = 0; i < values.size(); i++) {
            HBox configEntry = new HBox();
            Label title = new Label("Element " + i + ": ");
            configEntry.getChildren().add(title);
            ArrayEntry newEntry = new ArrayEntry(entry.getKey(), values, i);
            AppMain.configController.createUniqueControls(configEntry, newEntry);

            this.getChildren().add(configEntry);
        }
    }
    // Need this subclass to wrap the array and not lose the reference when making a key
    static class ArrayEntry implements Map.Entry<String, Object> {
        String key;
        ArrayList<Object> values;
        int index;
        public ArrayEntry(String key, ArrayList<Object> values, int index) {
            super();
            this.key = key;
            this.values = values;
            this.index = index;
        }

        @Override
        public String getKey() {
            return key;
        }

        @Override
        public Object getValue() {
            return values.get(index);
        }

        @Override
        public Object setValue(Object value) {
            return values.set(index, value);
        }
    }
}
