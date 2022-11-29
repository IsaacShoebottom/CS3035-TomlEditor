package ca.unb.cs3035.project;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;

import java.io.File;
import java.util.Map;

public class ConfigModel {
    File configFile;
    CommentedFileConfig fileConfig;
    Map<String, Object> configTree;
    Map<String, String> commentTree; //TODO: Find a proper way to add comments as tooltips (problem with library implementation that is blocking this)

    public void init() {
        if (configFile == null) {
            configFile = new File("config.toml");
        }
        this.fileConfig = CommentedFileConfig.of(configFile);
        fileConfig.load();
        AppMain.mainWindow.setTitle("TOMLEd" + " - " + configFile.getName());
        this.configTree = fileConfig.valueMap();
        this.commentTree = fileConfig.commentMap();
    }
}
