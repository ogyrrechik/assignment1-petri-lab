public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }
    public static void main(String[] args) {
        //NORMAL
        Microbe m = new Microbe("Bob", "E.coli", 50, 1.0);
        m.eat(10);
        check("normal: eat adds energy", m.getEnergy() == 60);

        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe kid = bob.divide();
        check("normal: parent keeps half energy", bob.getEnergy() == 45);
        check("normal: daughter has generation 2", kid.getGeneration() == 2);

        PetriDish d = new PetriDish("Test", 5);
        check("normal: add to empty dish", d.add(new Microbe("A", "E.coli")) == true);

        //BOUNDARY
        Microbe full = new Microbe("Max", "E.coli", 95, 1.0);
        full.eat(20);
        check("boundary: energy is capped at 100", full.getEnergy() == 100);

        Microbe edge = new Microbe("Edge", "E.coli", 80, 1.0);
        check("boundary: can divide at exactly 80", edge.canDivide());

        PetriDish small = new PetriDish("Small", 1);
        small.add(new Microbe("A", "E.coli"));
        check("boundary: add to full dish fails", small.add(new Microbe("B", "E.coli")) == false);

        //INVALID
        Microbe bad = new Microbe("", "E.coli", 500, -3);
        check("invalid: blank name becomes microbe", bad.getName().equals("microbe"));

        Microbe n = new Microbe("N", "E.coli");
        check("invalid: setSize NaN is rejected", n.setSize(Double.NaN) == false);

        Microbe hungry = new Microbe("H", "E.coli");
        check("invalid: eat negative food is rejected", hungry.eat(-5) == false);

        PetriDish zero = new PetriDish("Zero", 0);
        check("invalid: capacity 0 becomes 10", zero.getCapacity() == 10);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}