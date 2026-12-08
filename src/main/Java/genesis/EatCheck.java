package genesis;
import genesis.engine.Config;
import genesis.engine.Simulation;
import genesis.organism.Action;
import genesis.organism.Organism;
import genesis.world.Resource;

//TEMP - removed once proper tests are implemented
public class EatCheck {
    //ok or FAIL
    static void check(String name, boolean ok){
        System.out.println((ok ? "ok   " : "FAIL ") + name);
    }

    //ok or FAIL for one number
    static void check(String name, double actual, double expected){
        boolean ok = Math.abs(actual - expected) < 1e-9;
        System.out.println((ok ? "ok   " : "FAIL ") + name + ": " + actual + " (expected " + expected + ")");
    }

    //simulation with no organisms + no food, so each check sets up exactly what it needs
    static Simulation emptySimulation(){
        Config config = new Config(500, 500, 0, 20.0, 0, 100.0, 2.0, 0.3, 0.1, 0.05, 100.0, 5.0, 42L);
        return new Simulation(config);
    }

    //an organism that stands still so the energy it ends up with is easy to work out
    static Organism stillOrganism(double x, double y, double energy){
        return new Organism(0, x, y, 0, energy, sensors -> new Action(0, 0));
    }

    public static void main(String[] args){
        //on top of food: eats it (100 - 0.1 base cost + 20 food = 119.9)
        Simulation sim = emptySimulation();
        Resource food = new Resource(100, 100, 20);
        sim.getWorld().getResources().add(food);
        Organism o = stillOrganism(100, 100, 100);
        sim.getWorld().addOrganism(o);
        sim.tick();
        check("on food, energy", o.getEnergy(), 119.9);
        check("on food, food eaten", sim.getFoodEaten(), 1);
        check("on food, amount of food unchanged", sim.getWorld().getResources().size(), 1);
        check("on food, the food moved somewhere else", !sim.getWorld().getResources().contains(food));

        //far from food (50 away, reach is 5): doesn't eat (100 - 0.1 = 99.9)
        sim = emptySimulation();
        sim.getWorld().getResources().add(new Resource(150, 100, 20));
        o = stillOrganism(100, 100, 100);
        sim.getWorld().addOrganism(o);
        sim.tick();
        check("far from food, energy", o.getEnergy(), 99.9);
        check("far from food, food eaten", sim.getFoodEaten(), 0);

        //an organism that dies this tick doesnt get to eat
        sim = emptySimulation();
        sim.getWorld().getResources().add(new Resource(100, 100, 20));
        sim.getWorld().addOrganism(stillOrganism(100, 100, 0.05));
        sim.tick();
        check("dead organism doesn't eat", sim.getFoodEaten(), 0);

        //extinction: false while someone is alive, true once the last one has died
        sim = emptySimulation();
        check("no organisms, extinct", sim.isExtinct());
        sim.getWorld().addOrganism(stillOrganism(100, 100, 0.15));
        check("one organism, not extinct", !sim.isExtinct());
        sim.tick();     // 0.15 - 0.1 = 0.05 left
        check("still alive after one tick, not extinct", !sim.isExtinct());
        sim.tick();     // 0.05 - 0.1 = below zero
        check("starved, extinct", sim.isExtinct());

        //full run with the default config: same seed, same result
        int[] first = run();
        int[] second = run();
        check("same seed, same run", first[0] == second[0] && first[1] == second[1]);
        System.out.println("default run: extinct after " + first[0] + " ticks, " + first[1] + " food eaten");
    }

    //runs the default config until extinct (or 20000 ticks), returns {ticks, food eaten}
    static int[] run(){
        Simulation sim = new Simulation(Config.defaults());
        while(!sim.isExtinct() && sim.getTickCount() < 20000){
            sim.tick();
        }
        return new int[]{sim.getTickCount(), sim.getFoodEaten()};
    }
}