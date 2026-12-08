package genesis.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX window. Draws world each frame, shows live stats, provides start, pause
 * resume and stop controls
 * For now it is only a placeholder start menu, the buttons don't do anything yet.
 * Run it with Launcher (green arrow in IntelliJ) or mvn javafx:run.
 */
public class GuiApp extends Application {

    @Override
    public void start(Stage stage){
        Label title = new Label("Genesis");
        title.setStyle("-fx-font-size: 40px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitle = new Label("Emergent behaviour in evolving digital organisms");
        subtitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #b0b4c0;");

        //placeholder buttons - nothing happens when clicked
        Button start = menuButton("Start simulation");
        Button settings = menuButton("Settings");
        Button quit = menuButton("Quit");

        VBox menu = new VBox(14, title, subtitle, start, settings, quit);
        menu.setAlignment(Pos.CENTER);
        menu.setPadding(new Insets(30));
        menu.setStyle("-fx-background-color: #14161e;");
        VBox.setMargin(start, new Insets(24, 0, 0, 0));//space between title and buttons

        stage.setTitle("Genesis");
        stage.setScene(new Scene(menu, 600, 400));
        stage.setResizable(false);
        stage.show();
    }

    //menu button - all same size
    private Button menuButton(String text){
        Button button = new Button(text);
        button.setPrefWidth(200);
        return button;
    }
}