package genesis.gui;

import javafx.application.Application;

/**
 * Starts the app. Needed because a main class that extends Application can fail to start
 * from the IDE with "JavaFX runtime components are missing", this plain class avoids that.
 * Run this one with the green arrow.
 */
public class Launcher {
    public static void main(String[] args){
        Application.launch(GuiApp.class, args);
    }
}