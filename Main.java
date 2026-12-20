public class Main {
    public static void main(String[] args) {
        Team team = new Team(2);
        FootballPlayer dias = new FootballPlayer("Dias", 2, 7.5);
        FootballPlayer arman = new FootballPlayer("Arman");
        FootballPlayer ali = new FootballPlayer("Ali", 1, 6.0);

        System.out.println("Empty team average: " + team.averageRating());
        System.out.println("Search in empty team: " + team.findById(dias.getId()));
        System.out.println("Player IDs: " + dias.getId() + ", "
                + arman.getId() + ", " + ali.getId());
        System.out.println("Add Dias: " + team.add(dias));
        System.out.println("Add Arman: " + team.add(arman));
        System.out.println("Add Ali when full: " + team.add(ali));

        dias.setName("Dias A.");
        dias.setRating(8.0);
        System.out.println("Updated name and rating: " + dias.getName()
                + ", " + dias.getRating());
        System.out.println("Dias scores: " + dias.scoreGoal());
        System.out.println("Dias goals: " + dias.getGoals());
        System.out.println("Find Dias: " + team.findById(dias.getId()));
        System.out.println("Arman (short constructor): " + arman);
        System.out.println("Team average rating: " + team.averageRating());
        System.out.println("Fit players: " + team.countFit());

        dias.injure();
        System.out.println("Dias fit after injury: " + dias.isFit());
        System.out.println("Dias tries to score injured: " + dias.scoreGoal());
        System.out.println("Fit players after injury: " + team.countFit());
        dias.recover();
        System.out.println("Dias fit after recovery: " + dias.isFit());
        System.out.println("Fit players after recovery: " + team.countFit());

        System.out.println("Remove Dias: " + team.removeById(dias.getId()));
        System.out.println("Remove Dias again: " + team.removeById(dias.getId()));
        System.out.println("Add Ali after removal: " + team.add(ali));

        try {
            ali.setRating(11);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid rating rejected: " + e.getMessage());
        }
    }
}
