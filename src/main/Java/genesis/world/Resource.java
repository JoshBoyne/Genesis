package genesis.world;

/**
 * Food with a position and energy value. Removed from world when eaten
 */
public record Resource(double x, double y, double energy){
}
