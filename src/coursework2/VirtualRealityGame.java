package coursework2;


public class VirtualRealityGame extends ArcadeGame {
    private boolean requiresHeadset;
    private boolean requiresController;

    // constructor uses super for shared fields
    public VirtualRealityGame(String id, String name, int age, int price, boolean headset, boolean controller) {
        super(id, name, age, price);
        this.requiresHeadset = headset;
        this.requiresController = controller;
    }

    public boolean isRequiresHeadset() {
        return requiresHeadset;
    }

    public boolean isRequiresController() {
        return requiresController;
    }

    @Override
    public String toString() {
        return "Virtual Reality Game Game ID: " + gameId + ", Name: " + name + ", Min Age: " + minAge +
               ", Headset: " + requiresHeadset + ", Controller: " + requiresController +
               ", Price: £" + (basePrice / 100.0);
    }
}