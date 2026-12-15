package adventure;

/**
 * Represents the equipment, rewards and bonus items
 * available during Ember's adventure.
 */
public enum Item {

    SPEED_BOOST("Speed Boost", 2, 5),
    CLIMBING_ROPE("Climbing Rope", 1, 0),
    WATERPROOF_CAPE("Waterproof Cape", 1, 0),
    SILVER_FEATHER("Silver Feather", 1, 0),
    WIND_CHARM("Wind Charm", 1, 0),
    LANTERN("Lantern", 1, 0),
    MOONSEED("Moonseed", 1, 0),
    RIVER_PEARL("River Pearl", 1, 3),
    TAILWIND_SEED("Tailwind Seed", 1, 3),
    GLOWCAP("Glowcap", 1, 3);

    private final String label;
    private final int slots;
    private final int minutesSaved;

    /**
     * Creates an item with its name, required slots and time benefit.
     */
    Item(String label, int slots, int minutesSaved) {

        this.label = label;
        this.slots = slots;
        this.minutesSaved = minutesSaved;
    }

    /**
     * Returns the required backpack space.
     */
    public int getSlots() {
        return slots;
    }

    /**
     * Returns the number of minutes saved.
     */
    public int getMinutesSaved() {
        return minutesSaved;
    }

    /**
     * Checks whether an item is an optional bonus item.
     */
    public boolean isBonusItem() {
        return this == RIVER_PEARL || this == TAILWIND_SEED || this == GLOWCAP;
    }

    /**
     * Returns the readable item name.
     */
    @Override
    public String toString() {
        return label;
    }
}