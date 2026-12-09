package adventure;

/**
 * Runs Ember's adventure and demonstrates the game features.
 */
public class AdventureDemo {

    /**
     * Runs the sorting examples and Ember's adventure.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        LocationSortingDemo.showLocations();

        Ember ember = new Ember();

        // Starting items

        ember.collectItem(Item.SPEED_BOOST);
        ember.collectItem(Item.CLIMBING_ROPE);
        ember.useItem(Item.SPEED_BOOST);

        // River Gorge

        ember.visitResupply(Item.WATERPROOF_CAPE);
        ember.travel(Path.RIVER_GORGE);
        ember.returnToCamp(Path.RIVER_GORGE);

        // Cloud Ridge

        ember.visitResupply(null);
        ember.travel(Path.CLOUD_RIDGE);
        ember.returnToCamp(Path.CLOUD_RIDGE);

        // Whispering Forest

        ember.visitResupply(null);
        ember.travel(Path.WHISPERING_FOREST);

        // Finish the game

        System.out.println(
            "Win: " + ember.lightBeacon()
        );

        ember.showStatus();

        // Shows that Singleton returns the same object

        GameTimer first = GameTimer.getInstance();
        GameTimer second = GameTimer.getInstance();

        System.out.println(
            "Same timer: " + (first == second)
        );
    }
}