public final class FootballPlayer {
    private static int nextId = 1;

    private final int id;
    private String name;
    private int goals;
    private double rating;
    private boolean fit;

    public FootballPlayer(String name, int goals, double rating) {
        setName(name);
        setRating(rating);
        if (goals < 0) {
            throw new IllegalArgumentException("Goals cannot be negative");
        }
        this.goals = goals;
        this.fit = true;
        this.id = nextId++;
    }

    public FootballPlayer(String name) {
        this(name, 0, 5.0);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getGoals() {
        return goals;
    }

    public double getRating() {
        return rating;
    }

    public boolean isFit() {
        return fit;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public void setRating(double rating) {
        if (!Double.isFinite(rating) || rating < 0 || rating > 10) {
            throw new IllegalArgumentException("Rating must be from 0 to 10");
        }
        this.rating = rating;
    }

    public boolean scoreGoal() {
        if (!fit || goals == Integer.MAX_VALUE) {
            return false;
        }
        goals++;
        return true;
    }

    public void injure() {
        fit = false;
    }

    public void recover() {
        fit = true;
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + " | goals: " + goals
                + " | rating: " + rating + " | fit: " + fit;
    }
}
