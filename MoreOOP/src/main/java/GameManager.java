import chars.Character;

public class GameManager {

    public void fight(Character c1, Character c2) {
        printStats("Start", c1, c2);

        while (c1.isAlive() && c2.isAlive()) {
            c1.kick(c2);
            System.out.println("First character kicks second.");
            printSingle("Second", c2);

            if (!c2.isAlive()) {
                System.out.println("Second character dies.");
                break;
            }

            c2.kick(c1);
            System.out.println("Second character kicks first.");
            printSingle("First", c1);

            if (!c1.isAlive()) {
                System.out.println("First character dies.");
                break;
            }
        }

        if (c1.isAlive() && !c2.isAlive()) {
            System.out.println("Winner: First character (" + c1 + ")");
        } else if (!c1.isAlive() && c2.isAlive()) {
            System.out.println("Winner: Second character (" + c2 + ")");
        } else {
            System.out.println("Draw.");
        }
    }

    private void printStats(String title, Character c1, Character c2) {
        System.out.println(title + " info:");
        System.out.println("1. " + c1);
        System.out.println("2. " + c2);
    }

    private void printSingle(String label, Character c) {
        System.out.println(label + " character info: hp = " + c.getHp() + ", power = " + c.getPower());
    }
}