public class FootballPlayerTest {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        System.out.println("NORMAL");
        FootballPlayer dias = new FootballPlayer("Dias", 2, 7.5);
        FootballPlayer arman = new FootballPlayer("Arman");
        check("consecutive IDs", arman.getId() == dias.getId() + 1);
        check("short constructor defaults", arman.getGoals() == 0
                && arman.getRating() == 5.0 && arman.isFit());
        check("scoring adds a goal", dias.scoreGoal() && dias.getGoals() == 3);
        dias.injure();
        check("injured player cannot score", !dias.scoreGoal() && dias.getGoals() == 3);
        dias.recover();
        check("recovered player can score", dias.isFit() && dias.scoreGoal()
                && dias.getGoals() == 4);
        Team team = new Team(2);
        check("add and find", team.add(dias) && team.findById(dias.getId()) == dias);
        check("duplicate is rejected", !team.add(dias));
        check("average and fit count", team.add(arman)
                && team.averageRating() == 6.25 && team.countFit() == 2);
        dias.injure();
        check("fit count falls after injury", team.countFit() == 1);
        check("removal keeps next player", team.removeById(dias.getId())
                && team.findById(dias.getId()) == null && team.findById(arman.getId()) == arman);

        System.out.println("\nBOUNDARY");
        Team empty = new Team(1);
        check("empty team", empty.averageRating() == 0 && empty.countFit() == 0
                && empty.findById(1) == null && !empty.removeById(1));
        check("full team", empty.add(dias) && !empty.add(arman));
        FootballPlayer limit = new FootballPlayer("Limit", 0, 0);
        check("zero goals and zero rating", limit.getGoals() == 0 && limit.getRating() == 0);
        limit.setRating(10);
        check("maximum rating accepted", limit.getRating() == 10);
        FootballPlayer max = new FootballPlayer("Max", Integer.MAX_VALUE, 8);
        check("goal count cannot overflow", !max.scoreGoal()
                && max.getGoals() == Integer.MAX_VALUE);

        System.out.println("\nINVALID");
        try {
            new FootballPlayer("Dias", -1, 5);
            check("negative goals rejected", false);
        } catch (IllegalArgumentException e) {
            check("negative goals rejected", true);
        }
        try {
            dias.setName("  ");
            check("blank name rejected", false);
        } catch (IllegalArgumentException e) {
            check("blank name rejected", true);
        }
        try {
            dias.setRating(Double.NaN);
            check("NaN rating rejected", false);
        } catch (IllegalArgumentException e) {
            check("NaN rating rejected", true);
        }
        try {
            dias.setRating(11);
            check("rating above 10 rejected", false);
        } catch (IllegalArgumentException e) {
            check("rating above 10 rejected", true);
        }
        try {
            new Team(0);
            check("zero capacity rejected", false);
        } catch (IllegalArgumentException e) {
            check("zero capacity rejected", true);
        }
        try {
            team.add(null);
            check("null player rejected", false);
        } catch (IllegalArgumentException e) {
            check("null player rejected", true);
        }

        System.out.println("\nPassed: " + passed + ", failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
}
