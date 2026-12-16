public class Main {
    public static void main(String[] args) {
        Microbe bad = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + bad);

        PetriDish dish = new PetriDish("Dish A", 15);

        dish.add(new Microbe("Amina", "E.coli", 90, 1.0));
        dish.add(new Microbe("Travis", "E.coli", 30, 2.0));
        dish.add(new Microbe("Drake", "Yeast", 50, 3.0));
        dish.add(new Microbe("Don", "E.coli", 20, 1.0));
        dish.add(new Microbe("KanYe", "Yeast", 70, 2.0));

        dish.printReport();

        for (int t = 1; t <= 10; t++) {
            if (t <= 4) {
                dish.feedAll(30);
            }
            dish.tick();
            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Died and removed: " + removed);
            }
            dish.printReport();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}