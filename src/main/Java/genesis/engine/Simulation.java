package genesis.engine;
import genesis.controller.RandomController;
import genesis.organism.Action;
import genesis.organism.Organism;
import genesis.organism.Sensors;
import genesis.world.Resource;
import genesis.world.World;
import java.util.Random;
/**
 * Owns the world, config, DataLogger and the seeded random generator and runs the
 * tick loop. Called in GuiApp HeadlessRunner
 */
public class Simulation {
    private final Config config;
    private final Random rng;
    private final World world;
    private int tickCount = 0;
    private int nextId = 0;
    private int foodEaten = 0;

    public Simulation(Config config){
        this.config = config;
        this.rng = new Random(config.seed());
        this.world = new World(config.worldWidth(), config.worldHeight());

        //scatters the starting food
        for(int i = 0; i < config.startingResources(); i++){
            world.spawnResource(rng, config.resourceEnergy());
        }

        //creates the starting organisms at random positions while facing random directions
        for(int i = 0; i < config.startingOrganisms(); i++){
            double x = rng.nextDouble() * config.worldWidth();
            double y = rng.nextDouble() * config.worldHeight();
            double heading = rng.nextDouble() * 2 * Math.PI;
            world.addOrganism(new Organism(nextId++, x, y, heading, config.startingEnergy(), new RandomController(rng)));
        }
    }

    public void tick(){
        tickCount++;
        //add sense, decide, act, resolve, reproduce, log

        //each organism decides what to do then does it
        //will eventually split in 2 - everyone decides first then actions are applied
        for(Organism o : world.getOrganisms()){
            Sensors sensors = o.sense(world, config);
            Action action = o.decide(sensors);
            o.apply(action, config, world);
        }
        //remove the dead after the loop not inside it (can cause error)
        world.getOrganisms().removeIf(o -> !o.isAlive());

        //eating: each surviving organism eats the nearest food thats within reach
        //in list order so runs stay repeatable
        for(Organism o : world.getOrganisms()){
            Resource food = world.nearestResource(o.getX(), o.getY(), config.eatRadius());
            if(food != null){
                o.eat(food.energy());
                world.getResources().remove(food);
                //new food spawns somewhere else, so the amount stays the same
                world.spawnResource(rng, config.resourceEnergy());
                foodEaten++;
            }
        }
    }

    public boolean isExtinct(){
        return world.getOrganisms().isEmpty();
    }

    public World getWorld(){
        return world;
    }

    public int getTickCount(){
        return tickCount;
    }

    public int getFoodEaten(){
        return foodEaten;
    }
}
