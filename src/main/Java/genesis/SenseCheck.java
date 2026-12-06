package genesis;
import genesis.controller.RandomController;
import genesis.engine.Config;
import genesis.organism.Organism;
import genesis.organism.Sensors;
import genesis.world.Resource;
import genesis.world.World;

import java.util.Random;

/**
 * Temp check for UC01 (sensing) - will be deleted when main tests exist
 */
public class SenseCheck {
    //prints OK or FAIL for one value
    static void check(String name, double actual, double expected){
        boolean ok = Math.abs(actual - expected) < 1e-9;
        System.out.println((ok ? "ok   " : "FAIL ") + name + ": " + actual + " (expected " + expected + ")");
    }

    //organism at (x,y) facing the given direction
    static Organism organismAt(double x, double y, double heading, Config config){
        return new Organism(0, x, y, heading, config.startingEnergy(), new RandomController(new Random(1)));
    }

    //world with one resource in it
    static World worldWith(double resourceX, double resourceY){
        World world = new World(500, 500);
        world.getResources().add(new Resource(resourceX, resourceY, 20));
        return world;
    }

    public static void main(String[] args){
        Config config = Config.defaults();//sensor range 100

        //nothing in range: both resource inputs are 0
        Sensors s = organismAt(100, 100, 0, config).sense(new World(500, 500), config);
        check("nothing in range, proximity", s.resourceProximity(), 0);

        //resource 50 away, straight ahead: halfway through the range, angle 0
        s = organismAt(100, 100, 0, config).sense(worldWith(150, 100), config);
        check("ahead, proximity", s.resourceProximity(), 0.5);
        check("ahead, angle", s.resourceAngle(), 0);

        //resource 90 degrees to the left
        s = organismAt(100, 100, 0, config).sense(worldWith(100, 150), config);
        check("left, angle", s.resourceAngle(), 0.5);

        //resource directly behind
        s = organismAt(100, 100, 0, config).sense(worldWith(50, 100), config);
        check("behind, angle", Math.abs(s.resourceAngle()), 1.0);

        //further than the sensor range: not seen
        s = organismAt(0, 0, 0, config).sense(worldWith(150, 100), config);
        check("out of range, proximity", s.resourceProximity(), 0);

        //two resources: the nearer one is used (30 away, proximity = 0.7)
        World world = worldWith(180, 100);
        world.getResources().add(new Resource(130, 100, 20));
        s = organismAt(100, 100, 0, config).sense(world, config);
        check("nearest of two, proximity", s.resourceProximity(), 0.7);
    }
}
