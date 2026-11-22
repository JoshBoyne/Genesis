package genesis.controller;

import genesis.organism.Action;
import genesis.organism.Sensors;

/**
 * Decision-making interface: takes sensors and returns an action.
 * The rest of the engine only knows this interface - can be swapped with a random baseline/neural network
 */
public interface Controller {
    Action decide(Sensors sensors);
}
