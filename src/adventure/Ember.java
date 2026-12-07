
package adventure;

// Ember inherits Dragon and implements the interface
public class Ember extends Dragon implements ExplorationActions {

    // HAS-A relationship: Ember owns a Backpack
    private final Backpack backpack = new Backpack();

    // Shared Singleton timer
    private final GameTimer timer = GameTimer.getInstance();

    private int nextPath = 0;
    private boolean boostReady = false;
    private boolean boostTaken = false;

    public Ember() {
        super("Ember");
    }

    // Collect an item
    @Override
    public void collectItem(Item item) {

        if (item == Item.SPEED_BOOST
                && (nextPath != 0 || boostTaken)) {
            throw new IllegalStateException(
                "Speed Boost is only available once at the start"
            );
        }

        backpack.add(item);

        if (item == Item.SPEED_BOOST) {
            boostTaken = true;
        }

        System.out.println("Collected: " + item);
    }

    // Use an item
    @Override
    public void useItem(Item item) {

        if (item == Item.SPEED_BOOST && nextPath != 0) {
            throw new IllegalStateException(
                "Use Speed Boost before the first path"
            );
        }

        backpack.remove(item);

        if (item == Item.SPEED_BOOST) {
            boostReady = true;
        }

        System.out.println("Used: " + item);
    }

    // Visit a resupply stop, It costs two minutes
    @Override
    public void visitResupply(Item supply) {

        if (supply != null
                && supply != Item.CLIMBING_ROPE
                && supply != Item.WATERPROOF_CAPE
                && supply != Item.LANTERN) {

            throw new IllegalArgumentException(
                "Not a resupply item"
            );
        }

        if (supply != null && !backpack.canAdd(supply)) {
            throw new IllegalStateException(
                "Backpack is full"
            );
        }

        timer.spendMinutes(2);
        System.out.println("Resupply stop: 2 minutes");

        if (supply != null) {
            collectItem(supply);
        }
    }

    // Travel through a path
    @Override
    public void travel(Path path) {

        // Paths should be completed in a order
        if (nextPath >= Path.values().length
                || path != Path.values()[nextPath]) {

            throw new IllegalStateException(
                "Follow the path order"
            );
        }

        // Check the equipment for River Gorge
        if (path == Path.RIVER_GORGE) {

            if (!backpack.has(Item.CLIMBING_ROPE)
                    || !backpack.has(Item.WATERPROOF_CAPE)
                    || !backpack.canAdd(Item.SILVER_FEATHER)) {

                throw new IllegalStateException(
                    "Need Rope, Cape and a free slot"
                );
            }

        } else if (path == Path.CLOUD_RIDGE
                && !backpack.has(Item.SILVER_FEATHER)) {

            throw new IllegalStateException(
                "Need Silver Feather"
            );

        } else if (path == Path.WHISPERING_FOREST
                && !backpack.has(Item.WIND_CHARM)) {

            throw new IllegalStateException(
                "Need Wind Charm"
            );
        }

        // Speed Boost saves five minutes
        int cost = path.getMinutes() - (boostReady ? 5 : 0);

        timer.spendMinutes(cost);
        boostReady = false;

        // Use the crossing item only once
        if (path == Path.CLOUD_RIDGE) {
            useItem(Item.SILVER_FEATHER);
        }

        if (path == Path.WHISPERING_FOREST) {
            useItem(Item.WIND_CHARM);
        }

        // Collect the reward
        backpack.add(path.getReward());

        nextPath++;

        System.out.println(
            "Completed " + path + " (" + cost
            + " min), found " + path.getReward()
        );
    }

    // Return to Camp after a path
    @Override
    public void returnToCamp(Path path) {

        if (nextPath == 3
                || path.ordinal() != nextPath - 1) {

            throw new IllegalStateException(
                "Cannot return from this path"
            );
        }

        timer.spendMinutes(path.getMinutes());

        System.out.println(
            "Returned to Camp from " + path
        );
    }

    // Light the Village Beacon
    @Override
    public boolean lightBeacon() {

        if (nextPath != 3
                || !backpack.has(Item.MOONSEED)
                || timer.getMinutesLeft() <= 0) {

            return false;
        }

        useItem(Item.MOONSEED);

        System.out.println(
            "The Village Beacon is lit! Ember wins!"
        );

        return true;
    }

    // Display status
    @Override
    public void showStatus() {

        System.out.println(
            getName() + " | Time remaining: "
            + timer.getMinutesLeft()
        );

        backpack.show();
    }

    /*
     * Backpack is a NON-STATIC INNER CLASS
     * It belongs to Ember and uses a normal array
     *
     * Each position represents one backpack slot
     */
    private class Backpack {

        private final Item[] slots = new Item[3];

        // Check whether Ember has an item
        private boolean has(Item item) {

            for (Item stored : slots) {
                if (stored == item) {
                    return true;
                }
            }

            return false;
        }

        // Count empty slots
        private int freeSlots() {

            int free = 0;

            for (Item stored : slots) {
                if (stored == null) {
                    free++;
                }
            }

            return free;
        }

        // Check whether an item can fit
        private boolean canAdd(Item item) {

            return item != null
                    && !has(item)
                    && freeSlots() >= item.getSlots();
        }

        // Add an item to the array
        private void add(Item item) {

            if (!canAdd(item)) {
                throw new IllegalStateException(
                    "Not enough space for " + item
                );
            }

            int needed = item.getSlots();

            for (int i = 0;
                    i < slots.length && needed > 0;
                    i++) {

                if (slots[i] == null) {
                    slots[i] = item;
                    needed--;
                }
            }
        }

        // Remove an item from the array
        private void remove(Item item) {

            if (!has(item)) {
                throw new IllegalStateException(
                    "Not carrying " + item
                );
            }

            for (int i = 0; i < slots.length; i++) {

                if (slots[i] == item) {
                    slots[i] = null;
                }
            }
        }

        // Display backpack slots
        private void show() {

            System.out.print("Backpack: ");

            for (Item item : slots) {

                System.out.print(
                    "[" + (item == null ? "Empty" : item) + "] "
                );
            }

            System.out.println();
        }
    }
}
