public class Team {
    private final FootballPlayer[] players;
    private int size;

    public Team(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        players = new FootballPlayer[capacity];
        size = 0;
    }

    public boolean add(FootballPlayer player) {
        if (player == null) {
            throw new IllegalArgumentException("FootballPlayer cannot be null");
        }
        if (size == players.length || findById(player.getId()) != null) {
            return false;
        }
        players[size] = player;
        size++;
        return true;
    }

    public FootballPlayer findById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                return players[i];
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    players[j] = players[j + 1];
                }
                size--;
                players[size] = null;
                return true;
            }
        }
        return false;
    }

    public double averageRating() {
        if (size == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < size; i++) {
            total += players[i].getRating();
        }
        return total / size;
    }

    public int countFit() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (players[i].isFit()) {
                count++;
            }
        }
        return count;
    }
}
