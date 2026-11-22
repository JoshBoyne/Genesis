package genesis.engine;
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

    public Simulation(Config config){
        this.config = config;
        this.rng = new Random(config.seed());
        this.world = new World(config.worldWidth(), config.worldHeight());

        for(int i = 0; i < config.startingResources(); i++){
            world.spawnResource(rng, config.resourceEnergy());
        }
    }

    public void tick(){
        tickCount++;
        //add sense, decide, act, resolve, reproduce, log
    }

    public World getWorld(){
        return world;
    }

    public int getTickCount(){
        return tickCount;
    }
}
