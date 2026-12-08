package genesis.organism;

import genesis.controller.Controller;
import genesis.engine.Config;
import genesis.world.Resource;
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

    //works out what the organism can sense right now (UC01) - doesnt change anything
    public Sensors sense(World world, Config config){
        double energyFraction = Math.min(1.0, energy / config.startingEnergy()); //tops out at 1 even if its eaten
                                                                                 //more than it started with

        Resource nearest = world.nearestResource(x, y, config.sensorRange());
        if(nearest == null){
            return new Sensors(0.0, 0.0, energyFraction); //nothing in range so those inputs are 0
        }
        double dx = nearest.x() - x;
        double dy = nearest.y() - y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        double proximity = 1.0 - distance / config.sensorRange(); //1 = on top of it, 0 = at edge of range

        //angle to the resource minus the way its facing, wrapped in -PI...PI then scaled to -1...1
        double angle = Math.atan2(dy,dx) - heading;
        angle = Math.atan2(Math.sin(angle), Math.cos(angle));
        return new Sensors(proximity, angle / Math.PI, energyFraction);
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

    //gains energy of a food unit its just eaten
    public void eat(double amount){
        energy += amount;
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
