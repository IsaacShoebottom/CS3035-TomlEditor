package ca.unb.cs3035.project;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import javafx.beans.property.StringProperty;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class ConfigModel {
    File configFile;
    CommentedFileConfig fileConfig;
    Map<String, Object> configTree;
    Map<String, String> commentTree; //TODO: Find a proper way to add comments as tooltips (optional)
    HashMap<String, StringProperty> configValues = new HashMap<>();

    public void init() {
        this.fileConfig = CommentedFileConfig.of(configFile);
        fileConfig.load();
        this.configTree = fileConfig.valueMap();
        this.commentTree = fileConfig.commentMap();
    }
}
