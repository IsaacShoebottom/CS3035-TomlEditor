package ca.unb.cs3035.project;

import java.io.IOException;
import java.nio.file.Files;

public class TextController {

    public void init() throws IOException {
        //Initialize the model to make opening new file work
        AppMain.configModel.init();
        //Change the mode to text
        AppMain.appModel.mode = AppModel.Mode.TEXT;
        //Clear the content view and add the text view
        AppMain.appView.content.getChildren().clear();
        AppMain.appView.content.getChildren().add(AppMain.textView.textArea);
        //Set the text to the text from the config file
        AppMain.textView.textArea.setText(Files.readString(AppMain.configModel.configFile.toPath()));
    }
    public String getText() {
        //Return the text from the text area
        return AppMain.textView.textArea.getText();
    }
}
