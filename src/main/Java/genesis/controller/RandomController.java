package genesis.controller;

import genesis.organism.Action;
import genesis.organism.Sensors;

import java.util.Random;

/**
 * Random controller that picks random actions
 */
public class RandomController implements Controller{
    private final Random rng;

    //takes the Simulations random so runs stay reproducible
    public RandomController(Random rng){
        this.rng = rng;
    }

    @Override
    public Action decide(Sensors sensors){
        double turn = rng.nextDouble() * 2-1; //value from -1 - 1
        double move = rng.nextDouble(); //value from 0-1
        return new Action(turn, move);
    }
}
