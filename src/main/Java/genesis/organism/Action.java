package genesis.organism;

/**
 * Controllers output per tick: turn, move and eat, share, reproduce and signal strength.
 * Eat, share and reproduce happen when their output passes a threshold
 */
public record Action(double turn, double move) {

}
