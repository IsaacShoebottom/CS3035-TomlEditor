package ca.unb.cs3035.project;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class AppMain extends Application {
    public static final AppController appController = new AppController();
    public static final ConfigController configController = new ConfigController();
    public static final TextController textController = new TextController();
    public static final AppModel appModel = new AppModel();
    public static final TextPopupController textPopupController = new TextPopupController();
    public static final TextPopupView helpPopupView = new TextPopupView();
    public static final TextPopupView aboutPopupView = new TextPopupView();
    public static final TextPopupModel helpPopupModel = new TextPopupModel("Help",
            """
                    This is an application that will help you manage TOML configuration files
                                
                    It has two views:
                    - The view that presents the file in a way that has relevant controls for editing the file,
                    - The view that presents the file as plain text. Currently the only way to add new values is to use the plain text view.
                                    
                    Keyboard shortcuts:
                    Ctrl + S: Save the file
                    """
    );
    public static final TextPopupModel aboutPopupModel = new TextPopupModel("About",
            """
                    My cool logo
                    +-+-+-+-+-+-+
                    |T|O|M|L|E|d|
                    +-+-+-+-+-+-+
                                  
                    TOMLEd 1.0
                                    
                    This application was created by: Isaac Shoebottom (2022)
                    This is a student project for the course CS3035 at the University of New Brunswick
                    """
    );
    public static final SplashView splashView;
    public static final AppView appView = new AppView();
    public static final ConfigView configView = new ConfigView();
    public static final TextView textView = new TextView();
    public static ConfigModel configModel = new ConfigModel();
    public static Stage mainWindow;
    public static Scene appScene;

    static {
        try {
            splashView = new SplashView();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException, InterruptedException {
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

        // Load the splash screen from the splash view
        Scene splashScene = new Scene(splashView.splashPane, 600, 400);

        // Load the main application from the view class
        Scene scene = new Scene(appView.root, 600, 800);
        appScene = scene;
        appController.registerKeyBoardShortcuts();
        // Set the main window title
        stage.setTitle("TOMLEd");
        // Set the scene to be the splash screen and show it
        stage.show();
        stage.setScene(splashScene);

        // Make popup window stage
        helpPopupView.setDialog(new Stage());
        aboutPopupView.setDialog(new Stage());

        //Show the splash screen for 1.5 secs and then show the main application
        Thread.sleep(1500);
        stage.setScene(scene);

        // If config file exists, load it
        // If config file does not exist, prompt to open file
        if (configFile.exists()) {
            configModel.configFile = configFile;

        } else {
            appController.openFilePicker();
        }
        // Initialize the model (load the config file)
        configModel.init();
        // Open the config mode by default
        appController.openConfigMode();
        // Uncomment this to open the text mode by default
        //appController.openTextMode();
    }
}