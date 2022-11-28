package ca.unb.cs3035.project;

import javafx.fxml.FXML;
import javafx.stage.FileChooser;

public class AppController {
    @FXML
    public void openFilePicker() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Config File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Config Files", "*.toml"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );
        AppMain.configModel.configFile = fileChooser.showOpenDialog(AppMain.mainWindow);
    }

    @FXML
    public void saveFileToDisk() {
        AppMain.configModel.fileConfig.save();
    }
}