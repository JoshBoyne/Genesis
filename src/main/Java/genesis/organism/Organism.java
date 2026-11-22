package genesis.organism;

import genesis.controller.Controller;
import genesis.engine.Config;
import genesis.world.World;

/**
 * Agent with an id, parent id, position, heading, energy, age, generation, genome
 * and controller.
 * Senses the world, applies its controllers action and can reproduce
 *
 * Will add:
 *  - Parent id, generation, genome and reproduction
 */
public class Organism {
    private final int id; //unique - organisms can be told apart
    private double x, y, heading, energy;// heading - direction its facing, energy - dies when it reaches 0
    private int age;//no. of ticks its lived - starts at 0
    private final Controller controller;//the "brain" of the organism

    public Organism(int id, double x, double y, double heading, double energy, Controller controller){
        this.id = id;
        this.x = x;
        this.y = y;
        this.heading = heading;
        this.energy = energy;
        this.age = age;
        this.controller = controller;
    }

    //asks the controller what to do
    public Action decide(Sensors sensors){
        return controller.decide(sensors);
    }

    //carries out the action - turn, move at cost of energy
    public void apply(Action action, Config config, World world){
        //turn first then move in the new direction
        heading += action.turn() * config.turnRate();
        double distance = action.move() * config.maxSpeed();
        double newX = x + Math.cos(heading) * distance;
        double newY = y + Math.sin(heading) * distance;

        //only move if new position is inside world bounds - walls stop it but still costs energy
        if(world.isInside(newX, newY)){
            x = newX;
            y = newY;
        }
        //staying alive costs energy and moving costs more the further it goes
        energy -= config.baseEnergyCost() + config.moveEnergyCost() * distance;
        age++;
    }

    //alive while it has energy
    public boolean isAlive(){
        return energy > 0;
    }

    public int getId() {
        return id;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getHeading() {
        return heading;
    }

    public double getEnergy() {
        return energy;
    }

    public int getAge() {
        return age;
    }
}
