package genesis.world;
import genesis.organism.Organism;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * World bounds and everything in it: organisms, resources, dangers/hazards and signals.
 * Sorts out the organism eating, sharing and damage from hazards each tick
 */
public class World {
    private double width;
    private double height;
    //lists so the order is the same every run(for reproducibility)
    private final List<Resource> resources = new ArrayList<>();
    private final List<Organism> organisms = new ArrayList<>();


    public World(double width, double height){
        this.width = width;
        this.height = height;
    }

    //adds one food at a random position
    public void spawnResource(Random rng, double energy){
        resources.add(new Resource(rng.nextDouble() *width, rng.nextDouble() * height,energy));
    }

    public List<Resource> getResources(){
        return resources;
    }

    //true if the points inside the world bounds
    public boolean isInside(double x, double y){
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public void addOrganism(Organism o){
        organisms.add(o);
    }

    public List<Organism> getOrganisms(){
        return organisms;
    }
}
