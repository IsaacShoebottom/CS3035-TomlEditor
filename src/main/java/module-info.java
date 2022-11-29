module ca.unb.cs3035.project {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.electronwill.nightconfig.core;
    requires com.electronwill.nightconfig.toml;
    requires jfxtras.fxml;
    requires jfxtras.common;
    requires jfxtras.controls;


    opens ca.unb.cs3035.project to javafx.fxml;
    exports ca.unb.cs3035.project;
}