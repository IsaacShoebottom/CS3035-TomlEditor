package ca.unb.cs3035.project;

import com.electronwill.nightconfig.core.file.FileConfig;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

import java.io.File;
import java.util.Map;

public class ConfigModel {
    File configFile;
    FileConfig fileConfig;
    Map<String, Object> configTree;

    public void init() {
        this.fileConfig = FileConfig.of(configFile);
        fileConfig.load();
        this.configTree = fileConfig.valueMap();
    }
}
