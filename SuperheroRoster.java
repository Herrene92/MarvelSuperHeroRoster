import java.util.Locale;

public class SuperheroRoster {

    public static void main(String[] args) {

        String[] heroNames = {
                "Spider-Man", "Iron Man", "Black Widow", "Captain Marvel", "Hulk"
        };
        String[] abilities = {
                "Web-slinging & spider-sense",
                "Flying & high-tech armor",
                "Stealth & elite combat",
                "Cosmic energy manipulation & flight",
                "Super strength & regeneration"
        };
        int[] powerLevels = {85, 90, 80, 98, 95};

        System.out.println("== Roster (parallel arrays) ==");
        for (int i = 0; i < heroNames.length; i++) {
            System.out.printf("#%d %-15s | %-38s | Power: %d%n",
                    (i + 1), heroNames[i], abilities[i], powerLevels[i]);
        }

        System.out.println();
        System.out.println("== Search (parallel arrays) ==");
        searchHero(heroNames, abilities, powerLevels, "Hulk");
        searchHero(heroNames, abilities, powerLevels, "Wolverine");

        double avg = calculateAveragePower(powerLevels);
        System.out.printf("%nAverage Power Level: %.2f%n", avg);

        System.out.println();
        System.out.println("== Roster (Superhero objects) ==");
        Superhero[] roster = new Superhero[] {
                new Superhero("Spider-Man", "Web-slinging & spider-sense", 85),
                new Superhero("Iron Man", "Flying & high-tech armor", 90),
                new Superhero("Black Widow", "Stealth & elite combat", 80),
                new Superhero("Captain Marvel", "Cosmic energy manipulation & flight", 98),
                new Superhero("Hulk", "Super strength & regeneration", 95)
        };

        for (Superhero h : roster) {
            h.displayHero();
        }

        System.out.println();
        System.out.println("== Search (object array) ==");
        searchHeroObjects(roster, "Iron Man");
        searchHeroObjects(roster, "Thor");
    }

    public static void searchHero(String[] names, String[] abilities, int[] powerLevels, String target) {
        if (names == null || abilities == null || powerLevels == null ||
                names.length != abilities.length || names.length != powerLevels.length) {
            System.out.println("Roster data is inconsistent.");
            return;
        }

        String t = target == null ? "" : target.trim().toLowerCase(Locale.ROOT);
        boolean found = false;

        for (int i = 0; i < names.length; i++) {
            if (names[i] != null && names[i].trim().toLowerCase(Locale.ROOT).equals(t)) {
                System.out.printf("Found: %s | %s | Power: %d%n", names[i], abilities[i], powerLevels[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.printf("Hero '%s' not found.%n", target);
        }
    }

    public static double calculateAveragePower(int[] powerLevels) {
        if (powerLevels == null || powerLevels.length == 0) return 0.0;
        long sum = 0;
        for (int p : powerLevels) sum += p;
        return sum / (double) powerLevels.length;
    }

    public static void searchHeroObjects(Superhero[] roster, String target) {
        if (roster == null || roster.length == 0) {
            System.out.println("No heroes in roster.");
            return;
        }
        String t = target == null ? "" : target.trim().toLowerCase(Locale.ROOT);
        for (Superhero h : roster) {
            if (h != null && h.getName().trim().toLowerCase(Locale.ROOT).equals(t)) {
                System.out.print("Found: ");
                h.displayHero();
                return;
            }
        }
        System.out.printf("Hero '%s' not found.%n", target);
    }
}

class Superhero {

    private String name;
    private String ability;
    private int powerLevel;

    public Superhero(String name, String ability, int powerLevel) {
        this.name = name;
        this.ability = ability;
        this.powerLevel = powerLevel;
    } // <<--- missing brace added here

    public String getName() { return name; }
    public String getAbility() { return ability; }
    public int getPowerLevel() { return powerLevel; }

    public void displayHero() {
        System.out.printf("%-15s | %-38s | Power: %d%n", name, ability, powerLevel);
    }
}

