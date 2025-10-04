package coursework2;

public class CabinetGame extends ArcadeGame {

    // constructor uses super class to set common values
    public CabinetGame(String id, String name, int age, int price) {
        super(id, name, age, price);
    }
    @Override
    public String toString() {
        return "Cabinet Game ID: " + gameId + ", Name: " + name + ", Age Limit: " + minAge + ", Price: £" + (basePrice / 100.0);
    }
}
