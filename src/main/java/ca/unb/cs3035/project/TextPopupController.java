package ca.unb.cs3035.project;

import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;

public class TextPopupController {
    void popup(TextPopupView view, TextPopupModel model) {
        view.dialog.setTitle(model.title);

        view.text.setText(model.text);
        view.text.setPadding(new javafx.geometry.Insets(10, 10, 10, 10));
        view.text.setWrapText(true);
        VBox.setVgrow(view.text, javafx.scene.layout.Priority.ALWAYS);


        view.dialog.setScene(view.dialogScene);
        view.dialog.show();
    }
}
