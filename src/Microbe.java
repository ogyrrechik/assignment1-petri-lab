// Amina Shamshidinova, IT-2602
public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name, String species, int energy, double size) {
        if (name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
                this.name = name;
        }

        if (species == null || species.isBlank()) {
            this.species = "unknown";
        } else {
                this.species = species;
        }

        if (energy >= 0 && energy <= 100) {
            this.energy = energy;
        } else {
            this.energy = 50;
        }

        if (size >= 0.5 && size <= 10) {
            this.size = size;
        } else {
            this.size = 1.0;
        }
        this.alive = true;
        this.generation = 1;
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    public String getName() { return name; }
    public int getEnergy() { return energy; }
    public boolean isAlive() { return alive; }
    public String getSpecies() { return species; }
    public double getSize() { return size; }
    public int getGeneration() { return generation; }

    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setSize(double size) {
        if (!(size >= 0.5 && size <= 10.0)) {
            return false;
        }
        this.size = size;
        return true;
    }

    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }

    public boolean canDivide() {
        return alive && energy >= 80;
    }

    public boolean eat(int food) {
        if (!alive || food <=0) {
            return false;
        }

        if (food >= 100 - energy) {
            this.energy = 100;
        } else {
            energy += food;
        }
        return true;
    }

    public void live() {
        if (!alive) { return; }
        energy -= metabolism();
        if (energy <= 0) { energy = 0; alive = false; }
    }

    public Microbe divide() {
        if (!canDivide()) {
            return null;
        }
        energy = energy / 2;
        Microbe daughter = new Microbe(name + "-g" + (generation + 1), species, energy, size);
        daughter.generation = generation + 1;
        return daughter;
    }

    public String toString() {
        return String.format("%s %s gen %d | energy %d | size %.1f | %s",
                name, species, generation, energy, size, alive ? "alive" : "dead");
    }
}