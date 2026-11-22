package genesis.world;

/**
 * Food with a position and energy value. Removed from world when eaten
 * Record so it only holds data and doesnt have any behaviour
 */
public record Resource(double x, double y, double energy){
}
