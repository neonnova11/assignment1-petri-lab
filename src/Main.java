public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Student's Petri Dish", 12);

        Microbe invalid = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        // Replace StudentName with your own name before submission.
        dish.add(new Microbe("StudentName", "E.coli", 100, 0.5));
        dish.add(new Microbe("Rapid", "Bacillus", 95, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 80, 0.5));
        dish.add(new Microbe("Heavy", "Bacillus", 20, 10.0));
        dish.add(new Microbe("Fragile", "E.coli", 3, 10.0));

        for (int tick = 1; tick <= 8; tick++) {
            if (tick == 2 || tick == 5) dish.feedAll(20);
            int daughters = dish.tick();
            System.out.println("Daughters added this tick: " + daughters);
            int removed = dish.removeDead();
            System.out.println("Dead microbes removed: " + removed);
            dish.printReport();
            System.out.println();
        }

        System.out.println("FINAL RESULTS");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
