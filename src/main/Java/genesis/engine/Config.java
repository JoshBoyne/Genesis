package genesis.engine;

/**
 * Every simulation parameter (world size, starting pop, resource density, mutation rate
 * and strength, energy costs, seed, communication on/off) and validates them
 * More parameters will be added when new features are added.
 *
 * "worldWidth" = width of world
 * "worldHeight" = height of world
 * "startingResources" = how many food units are spawned at the start
 * "resourceEnergy" = energy each food unit gives when eaten
 * "startingOrganisms" = how many organisms are spawned at the start
 * "startingEnergy" = energy each organism starts with
 * "maxSpeed" = the furthest an organism can move in one tick
 * "turnRate" = most an organism can turn in one tick
 * "baseEnergyCost" = energy used every tick to stay alive
 * "moveEnergyCost" = extra energy used for each unit of distance the organism has moved
 * "sensorRange" = how far the organism can sense - anything further cant be seen
 * "eatRadius" = how close an organism has to be to a food unit to eat it
 * "seed" = seed for random generator - same seed gives same run
 */
public record Config(int worldWidth, int worldHeight, int startingResources, double resourceEnergy,
                     int startingOrganisms, double startingEnergy, double maxSpeed,
                     double turnRate, double baseEnergyCost, double moveEnergyCost,
                     double sensorRange, double eatRadius, long seed){

    public Config{// runs when a config is created
        if(worldWidth <= 0 || worldHeight <= 0){
            throw new IllegalArgumentException("Invalid world sizes - must be positive");
        }
        if(startingOrganisms < 0 || startingEnergy <= 0){
            throw new IllegalArgumentException("Need a positive population and starting energy");
        }
        if(maxSpeed <= 0 || turnRate <= 0 || baseEnergyCost < 0 || moveEnergyCost < 0){
            throw new IllegalArgumentException("Speed and turn rate must be positive and costs can't be negative");
        }
        if(sensorRange <= 0 || eatRadius <= 0){
            throw new IllegalArgumentException("Sensor range and eat radius must be positive");
        }
    }

    //starting values - will be changed later
    public static Config defaults(){
        return new Config(500, 500, 100, 20.0, 50, 100.0, 2.0, 0.3, 0.1, 0.05, 100.0, 5.0, 42L);
    }

}
