package ca.unb.cs3035.project;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class AppMain extends Application {
    public static final AppController appController = new AppController();
    public static ConfigModel configModel = new ConfigModel();
    public static final ConfigController configController = new ConfigController();

    public static Stage mainWindow;
    @Override
    public void start(Stage stage) throws IOException {
        // Store the main window for later use
        mainWindow = stage;
        // This code is only used to load parameters, and then quickly pass any relevant model data into the model
        // Load application launch arguments
        Parameters params = getParameters();
        // Load config file passed in as argument
        File configFile = new File("");
        if (params.getRaw().size() > 0) {
            configFile = new File(params.getRaw().get(0));
        }

        FXMLLoader fxmlLoader = new FXMLLoader(AppMain.class.getResource("AppView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 800);
        stage.setTitle("ConfEd");
        stage.setScene(scene);
        stage.show();

        // If config file exists, load it
        // If config file does not exist, prompt to open file
        if (configFile.exists()) {
            configModel.configFile = configFile;

        } else {
            appController.openFilePicker();
        }
        configModel.init();
        configController.init();
    }

    public static void main(String[] args) {
        launch(args);
    }
}