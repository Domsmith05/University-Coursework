package coursework2;


public class ArcadeGame {
    protected String gameId;
    protected String name;
    protected int minAge;
    protected int basePrice;

    // set all shared info
    public ArcadeGame(String gameId, String name, int minAge, int basePrice) {
        this.gameId = gameId;
        this.name = name;
        this.minAge = minAge;
        this.basePrice = basePrice;
    }
    // getters
    public String getGameId() {
        return gameId;
    }
    public String getName() {
        return name;
    }
    public int getMinAge() {
        return minAge;
    }
    public int getBasePrice() {
        return basePrice;
    }
}