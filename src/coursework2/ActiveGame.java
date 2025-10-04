package coursework2;


public class ActiveGame extends ArcadeGame {
    private int numberOfPlayers;

    // constructor uses super for common fields
    public ActiveGame(String id, String name, int age, int price, int players) {
        super(id, name, age, price);
        this.numberOfPlayers = players;
    }
    public int getNumberOfPlayers() {
        return numberOfPlayers;
    }

    @Override
    public String toString() {
        return "Active Game Game ID: " + gameId + ", Name: " + name + ", Min Age: " + minAge +
               ", Players: " + numberOfPlayers + ", Price: £" + (basePrice / 100.0);
    }
}
