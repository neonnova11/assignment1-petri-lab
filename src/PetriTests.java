public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        System.out.println("NORMAL CASES");

        Microbe normal = new Microbe("A", "E.coli", 60, 2.0);
        check("normal constructor", normal.getEnergy() == 60
                && normal.getSize() == 2.0 && normal.isAlive());

        check("eat and metabolism", normal.eat(10)
                && normal.getEnergy() == 70 && normal.metabolism() == 6);

        Microbe parent = new Microbe("Parent", "E.coli", 90, 1.0);
        Microbe daughter = parent.divide();
        check("division creates daughter", daughter != null
                && parent.getEnergy() == 45 && daughter.getEnergy() == 45
                && daughter.getGeneration() == 2
                && daughter.getName().equals("Parent-g2"));

        PetriDish growingDish = new PetriDish("Growing", 4);
        Microbe growing = new Microbe("GrowingMicrobe", "E", 90, 0.5);
        growingDish.add(growing);
        growingDish.feedAll(10);
        int daughters = growingDish.tick();
        check("feedAll and tick", daughters == 1
                && growingDish.getTickNumber() == 1
                && growingDish.getCount() == 2);

        PetriDish group = new PetriDish("Group", 3);
        Microbe strong = new Microbe("Strong", "E", 80, 1.0);
        Microbe weak = new Microbe("Weak", "E", 60, 1.0);
        Microbe dead = new Microbe("Dead", "E", 0, 1.0);
        dead.live();
        group.add(strong);
        group.add(weak);
        group.add(dead);

        check("alive count, strongest and average",
                group.countAlive() == 2
                        && group.strongest() == strong
                        && group.averageEnergy() == 70.0);

        System.out.println();
        System.out.println("BOUNDARY CASES");

        Microbe zero = new Microbe("Zero", "E", 0, 1.0);
        zero.live();
        check("zero energy is valid and dies after live",
                !zero.isAlive() && zero.getEnergy() == 0);

        Microbe maximum = new Microbe("Maximum", "E", 100, 1.0);
        maximum.eat(100);
        check("maximum energy stays at 100",
                maximum.getEnergy() == 100);

        Microbe sizes = new Microbe("Minimum", "E", 50, 0.5);
        check("minimum and maximum sizes are accepted",
                sizes.getSize() == 0.5
                        && sizes.setSize(10.0)
                        && sizes.getSize() == 10.0);

        Microbe threshold = new Microbe("Threshold", "E", 80, 1.0);
        check("division threshold is 80", threshold.canDivide());

        PetriDish empty = new PetriDish("Empty", 3);
        check("empty dish boundary values",
                empty.averageEnergy() == 0.0
                        && empty.strongest() == null
                        && empty.countAlive() == 0);

        System.out.println();
        System.out.println("INVALID INPUT CASES");

        Microbe badEnergy = new Microbe("Bad", "E", 101, 1.0);
        check("invalid constructor energy defaults to 50",
                badEnergy.getEnergy() == 50);

        Microbe badValues = new Microbe("   ", null, 50, 11.0);
        check("blank name, null species and invalid size defaults",
                badValues.getName().equals("microbe")
                        && badValues.getSpecies().equals("unknown")
                        && badValues.getSize() == 1.0);

        Microbe setters = new Microbe("Keep", "E", 50, 2.0);
        check("setName rejects blank and null",
                !setters.setName(" ")
                        && !setters.setName(null)
                        && setters.getName().equals("Keep"));

        check("setSize rejects NaN and out-of-range values",
                !setters.setSize(Double.NaN)
                        && !setters.setSize(0.4)
                        && !setters.setSize(10.1)
                        && setters.getSize() == 2.0);

        Microbe noFood = new Microbe("NoFood", "E", 50, 1.0);
        noFood.live();

        PetriDish limited = new PetriDish("Limited", 1);
        limited.add(noFood);

        check("invalid food, null/full add and invalid indexes are rejected",
                !noFood.eat(0)
                        && !noFood.eat(-5)
                        && !limited.add(null)
                        && !limited.add(new Microbe("Extra", "E"))
                        && limited.get(-1) == null
                        && limited.get(1) == null);

        System.out.println();
        System.out.println("--------------------");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}