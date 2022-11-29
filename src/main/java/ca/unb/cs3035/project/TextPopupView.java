package ca.unb.cs3035.project;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TextPopupView {
    Stage dialog;
    VBox dialogVbox = new VBox();
    Label text = new Label();
    Scene dialogScene = new Scene(dialogVbox, 400, 400);

    public void setDialog(Stage dialog) {
        this.dialog = dialog;
        dialogVbox.getChildren().add(text);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(AppMain.mainWindow);
    }
}
