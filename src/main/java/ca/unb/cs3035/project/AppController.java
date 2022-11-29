package ca.unb.cs3035.project;

import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.stage.FileChooser;

import java.io.IOException;
import java.nio.file.Files;

public class AppController {
    public void openFilePicker() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Config File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Config Files", "*.toml"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );
        AppMain.configModel.configFile = fileChooser.showOpenDialog(AppMain.mainWindow);
        AppMain.configController.init();
    }

    public void registerKeyBoardShortcuts() {
        AppMain.appScene.addEventFilter(KeyEvent.KEY_PRESSED, new EventHandler<>() {
            final KeyCombination keyComb = KeyCombination.keyCombination("Ctrl+S");

            @Override
            public void handle(KeyEvent event) {
                if (keyComb.match(event)) {
                    try {
                        saveFileToDisk();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    public void saveFileToDisk() throws IOException {
        if (AppMain.appModel.mode == AppModel.Mode.CONFIG) {
            AppMain.configModel.fileConfig.save();
        } else if (AppMain.appModel.mode == AppModel.Mode.TEXT) {
            Files.writeString(AppMain.configModel.configFile.toPath(), AppMain.textController.getText());
        }
    }

    public void openTextMode() throws IOException {
        AppMain.appView.content.setPadding(new Insets(0));
        AppMain.textController.init();
    }

    void openConfigMode() throws IOException {
        AppMain.appView.content.setPadding(new Insets(5));
        AppMain.configController.init();
    }
}