package genesis.gui;

import javafx.beans.binding.Bindings;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

/**
 * Main page, shown after "Start simulation" is pressed
 * Only the design for now - buttons dont do anything and the stats/status are sample values
 */
public class MainPage extends BorderPane {
    private static final String BACKGROUND = "-fx-background-color: #14161e;";
    private static final String TEXT = "-fx-text-fill: white;";
    private static final String LINE = "#444a5a";

    public MainPage(){
        setStyle(BACKGROUND);
        setTop(buildToolbar());
        setCenter(new WorldView());
        setRight(buildStatsPanel());
        setBottom(buildStatusBar());
    }

    //top bar - Start/Stop/Reset with speed slider next to them
    private HBox buildToolbar(){
        //placeholder buttons - nothing happens when clicked
        Button start = new Button("Start");
        Button stop = new Button("Stop");
        Button reset = new Button("Reset");

        Slider speed = new Slider(1, 10, 1);
        speed.setPrefWidth(180);
        speed.setMajorTickUnit(1);
        speed.setMinorTickCount(0);
        speed.setSnapToTicks(true);

        Label speedValue = label("1x");
        speedValue.textProperty().bind(Bindings.format("%.0fx", speed.valueProperty()));

        HBox bar = new HBox(10, start, stop, reset, spacer(24), label("Speed:"), speed, speedValue);
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(14, 16, 14, 16));
        bar.setStyle("-fx-border-color: transparent transparent " + LINE + " transparent; -fx-border-width: 0 0 1 0;");
        return bar;
    }

    //right side - live stats at top, legend underneath, line separating it from the world
    private VBox buildStatsPanel(){
        //sample values from the wireframe
        GridPane stats = new GridPane();
        stats.setHgap(16);
        stats.setVgap(6);
        addStat(stats, 0, "Tick:", "1240");
        addStat(stats, 1, "Organisms:", "37");
        addStat(stats, 2, "Resources:", "85");
        addStat(stats, 3, "Avg Energy:", "54.2");
        ColumnConstraints names = new ColumnConstraints();
        ColumnConstraints values = new ColumnConstraints();
        values.setHgrow(Priority.ALWAYS);
        stats.getColumnConstraints().addAll(names, values);

        Circle hazardShape = new Circle(6, Color.rgb(255, 80, 80, 0.22));
        hazardShape.setStroke(WorldView.HAZARD_COLOR);
        VBox legend = new VBox(8,
                legendRow(new Circle(5, WorldView.ORGANISM_COLOR), "Organism"),
                legendRow(new Circle(3, WorldView.FOOD_COLOR), "Food"),
                legendRow(hazardShape, "Hazard"));

        Region gap = new Region();
        VBox.setVgrow(gap, Priority.ALWAYS);//pushes the legend down

        VBox panel = new VBox(20, stats, gap, legend);
        panel.setPadding(new Insets(20));
        panel.setPrefWidth(240);
        panel.setStyle("-fx-border-color: transparent transparent transparent " + LINE + ";"
                + "-fx-border-width: 0 0 0 1; -fx-border-style: dashed;");
        return panel;
    }

    // bottom bar: seed and status
    private HBox buildStatusBar(){
        //same status from the wireframes
        HBox bar = new HBox(14, label("Seed: 42"), label("|"), label("Status: running"));
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(12, 16, 12, 16));
        bar.setStyle("-fx-border-color: " + LINE + " transparent transparent transparent; -fx-border-width: 1 0 0 0;");
        return bar;
    }

    //one row of the stats - name on left, value on right
    private void addStat(GridPane grid, int row, String name, String value){
        Label valueLabel = label(value);
        grid.add(label(name), 0, row);
        grid.add(valueLabel, 1, row);
        GridPane.setHalignment(valueLabel, HPos.RIGHT);
    }

    //legend row - small shape with the name
    private HBox legendRow(Circle shape, String name){
        HBox row = new HBox(10, shape, label(name));
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    //white text label
    private Label label(String text){
        Label label = new Label(text);
        label.setStyle(TEXT);
        return label;
    }

    //empty gap of the given width
    private Region spacer(double width){
        Region gap = new Region();
        gap.setPrefWidth(width);
        return gap;
    }
}