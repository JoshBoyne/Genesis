package genesis.gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * World Canvas - placeholder design for now
 *
 *  The world is drawn on a canvas that fills the whole area. Nothing on it is a separate object,
 *  every time a redraw happens, it clears it and paints everything again (background, world, hazards,
 *  food, organisms - done in that order so organisms are on top)
 *  Everything is positioned in world units (e.g. 500x500). The canvas transform turns the world units
 *  into screen pixels so the drawing code never has to work out what the pixel positions are itself
 */
public class WorldView extends Pane {
    //the colours are shared with the legend on the main page so they always match
    public static final Color ORGANISM_COLOR = Color.DEEPSKYBLUE;
    public static final Color FOOD_COLOR = Color.LIMEGREEN;
    public static final Color HAZARD_COLOR = Color.rgb(255, 80, 80);

    private static final double WORLD_SIZE = 500;       //500x500

    //zoom levels - 1.0 = 100%
    private static final double[] ZOOM_LEVELS = {0.5, 0.75, 1.0, 1.5, 2.0, 3.0};
    private static final int START_ZOOM = 2;
    private record SampleOrganism(double x, double y, double heading){}
    private record SampleFood(double x, double y){}
    private record SampleHazard(double x, double y, double radius){}

    private final List<SampleOrganism> organisms = new ArrayList<>();
    private final List<SampleFood> food = new ArrayList<>();
    private final List<SampleHazard> hazards = new ArrayList<>();

    private final Canvas canvas = new Canvas();
    private final HBox zoomBox;
    private final Label zoomLabel = new Label("100%");
    private final Button zoomOut = new Button("-");
    private final Button zoomIn = new Button("+");
    private int zoomIndex = START_ZOOM;

    public WorldView(){
        //fixed seed so sample items are always in same places
        Random rng = new Random(3);
        for(int i = 0; i < 14; i++){
            organisms.add(new SampleOrganism(randomPosition(rng), randomPosition(rng), rng.nextDouble() * 2 * Math.PI));
        }
        for(int i = 0; i < 35; i++){
            food.add(new SampleFood(randomPosition(rng), randomPosition(rng)));
        }
        hazards.add(new SampleHazard(130, 140, 60));
        hazards.add(new SampleHazard(380, 330, 75));
        hazards.add(new SampleHazard(410, 90, 40));

        //zoom controls
        zoomOut.setPrefWidth(32);
        zoomIn.setPrefWidth(32);
        zoomLabel.setStyle("-fx-text-fill: white;");
        zoomLabel.setMinWidth(44);
        zoomLabel.setAlignment(Pos.CENTER);
        zoomOut.setOnAction(e -> setZoom(zoomIndex - 1));
        zoomIn.setOnAction(e -> setZoom(zoomIndex + 1));
        zoomBox = new HBox(6, zoomOut, zoomLabel, zoomIn);
        zoomBox.setAlignment(Pos.CENTER);
        zoomBox.setPadding(new Insets(0));

        //canvas first so zoom buttons are drawn on top of it
        getChildren().addAll(canvas, zoomBox);
        updateZoomControls();
    }

    //a random spot atleast 20 units in from the edge of the borders
    private double randomPosition(Random rng){
        return 20 + rng.nextDouble() * (WORLD_SIZE - 40);
    }

    private void setZoom(int index){
        if(index < 0 || index >= ZOOM_LEVELS.length){
            return;
        }
        zoomIndex = index;
        updateZoomControls();
        draw();
    }

    //shows current zoom - greys out when it cant go further
    private void updateZoomControls(){
        zoomLabel.setText(Math.round(ZOOM_LEVELS[zoomIndex] * 100) + "%");
        zoomOut.setDisable(zoomIndex == 0);
        zoomIn.setDisable(zoomIndex == ZOOM_LEVELS.length - 1);
    }

    //called by Javafx when the size changes - resizes canvas to fill the area and redraws
    @Override
    protected void layoutChildren(){
        canvas.setWidth(getWidth());
        canvas.setHeight(getHeight());
        zoomBox.autosize();
        zoomBox.relocate(12, getHeight() - zoomBox.getHeight() - 12);
        draw();
    }

    //draws world from scratch, centered in the view and scaled by the zoom
    private void draw(){
        GraphicsContext gc = canvas.getGraphicsContext2D();
        double width = canvas.getWidth();
        double height = canvas.getHeight();

        //clear the previous frame by painting over the whole canvas
        gc.setFill(Color.web("#14161e"));
        gc.fillRect(0, 0, width, height);

        double scale = Math.min(width, height) * 0.9 / WORLD_SIZE * ZOOM_LEVELS[zoomIndex];

        gc.save();
        gc.translate(width / 2, height / 2);
        gc.scale(scale, scale);
        gc.translate(-WORLD_SIZE / 2, -WORLD_SIZE / 2);

        //the world itself
        gc.setFill(Color.web("#1b1e29"));
        gc.fillRect(0, 0, WORLD_SIZE, WORLD_SIZE);
        gc.setStroke(Color.web("#5a6072"));
        gc.setLineWidth(2 / scale);
        gc.strokeRect(0, 0, WORLD_SIZE, WORLD_SIZE);

        //hazards - red zone, drawn first so teh food + organisms show on top of it
        for(SampleHazard h : hazards){
            gc.setFill(Color.rgb(255, 80, 80, 0.22));
            gc.fillOval(h.x() - h.radius(), h.y() - h.radius(), h.radius() * 2, h.radius() * 2);
            gc.setStroke(HAZARD_COLOR);
            gc.setLineWidth(1.5 / scale);
            gc.strokeOval(h.x() - h.radius(), h.y() - h.radius(), h.radius() * 2, h.radius() * 2);
        }

        //food - small dots
        gc.setFill(FOOD_COLOR);
        for(SampleFood f : food){
            gc.fillOval(f.x() - 3.5, f.y() - 3.5, 7, 7);
        }

        //organisms - circle with line showing the way its facing
        for(SampleOrganism o : organisms){
            gc.setFill(ORGANISM_COLOR);
            gc.fillOval(o.x() - 6, o.y() - 6, 12, 12);
            gc.setStroke(Color.WHITE);
            gc.setLineWidth(1.5 / scale);
            //heading is an angle in radius, cos + sin turn it into a direction, then * 14 sets how long the line is
            gc.strokeLine(o.x(), o.y(), o.x() + Math.cos(o.heading()) * 14, o.y() + Math.sin(o.heading()) * 14);
        }

        gc.restore();
    }
}