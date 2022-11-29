package ca.unb.cs3035.project;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class AppView {
    BorderPane root = new BorderPane();
    MenuBar menuBar = new MenuBar();
    Menu fileMenu = new Menu("File");
    MenuItem openFilePicker = new MenuItem("Open");
    MenuItem saveFileToDisk = new MenuItem("Save");
    Menu viewMenu = new Menu("View");
    MenuItem configMode = new MenuItem("Config Mode");
    MenuItem textMode = new MenuItem("Text Mode");
    Menu helpMenu = new Menu("Help");
    MenuItem help = new MenuItem("Help");
    MenuItem about = new MenuItem("About");

    VBox content = new VBox();

    public AppView() {
        fileMenu.getItems().addAll(openFilePicker, saveFileToDisk);
        viewMenu.getItems().addAll(configMode, textMode);
        helpMenu.getItems().addAll(help, about);
        menuBar.getMenus().addAll(fileMenu, viewMenu, helpMenu);
        root.setTop(menuBar);
        root.setCenter(content);

        openFilePicker.setOnAction(e -> AppMain.appController.openFilePicker());
        saveFileToDisk.setOnAction(e -> {
            try {
                AppMain.appController.saveFileToDisk();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        configMode.setOnAction(e -> {
            try {
                AppMain.appController.openConfigMode();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        textMode.setOnAction(e -> {
            try {
                AppMain.appController.openTextMode();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        help.setOnAction(e -> AppMain.textPopupController.popup(AppMain.helpPopupView, AppMain.helpPopupModel));
        about.setOnAction(e -> AppMain.textPopupController.popup(AppMain.aboutPopupView, AppMain.aboutPopupModel));
    }
}
