package genesis.engine;

/**
 * Every simulation parameter (world size, starting pop, resource density, mutation rate
 * and strength, energy costs, seed, communication on/off) and validates them
 *
 * More parameters will be added when new features are added.
 */
public record Config(int worldWidth, int worldHeight, int startingResources, double resourceEnergy,
                     int startingOrganisms, double startingEnergy, double maxSpeed,
                     double turnRate, double baseEnergyCost, double moveEnergyCost, long seed){

    public Config{// runs when a config is created
        if(worldWidth <= 0 || worldHeight <= 0){
            throw new IllegalArgumentException("Invalid world sizes - must be positive");
        }
    }

    //starting values - will be changed later
    public static Config defaults(){
        return new Config(500, 500, 100, 20.0, 50, 100.0, 2.0, 0.3, 0.1, 0.05, 42L);
    }

}
