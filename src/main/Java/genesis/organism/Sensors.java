package genesis.organism;

/**
 * What an organism senses for each tick, every value is scaled so a neural network can use it
 * directly, and 0 means "nothing there"
 * Only the nearest resource and the orgnaisms own energy for now
 *
 * organisms, hazards and signals added later
 *
 * "resourceProximity" = how close the nearest resource in range is: 1 = right on top, 0 = nothing in range
 * "resourceAngle" = direction of the resource relative to where the organisms facing:
 *                   0 = straight ahead, 0.5 = 90 degrees to the left, -0.5 = 90 degrees to the right,
 *                   +-1 = directly behind the organism
 * "energy" = the organisms own energy as a fraction of the starting energy (full)
 */
public record Sensors(double resourceProximity, double resourceAngle, double energy) {
    public Sensors{
        if(Double.isNaN(resourceProximity)){
            resourceProximity = 0.0;
        }
        if(Double.isNaN(resourceAngle)){
            resourceAngle = 0.0;
        }
        if(Double.isNaN(energy)){
            energy = 0.0;
        }
    }
}
