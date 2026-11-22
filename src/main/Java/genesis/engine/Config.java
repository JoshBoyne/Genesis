package genesis.engine;

/**
 * Every simulation parameter (world size, starting pop, resource density, mutation rate
 * and strength, energy costs, seed, communication on/off and validates them
 */
public record Config(int worldWidth, int worldHeight, int startingResources, double resourceEnergy, long seed){

    public Config{// runs when a config is created
        if(worldWidth <= 0 || worldHeight <= 0){
            throw new IllegalArgumentException("Invalid world sizes - must be positive");
        }
    }

    public static Config defaults(){
        return new Config(500, 500, 100, 20.0, 42L);
    }

}
