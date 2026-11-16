
package adventure;

// Items available in the game
public enum Item {

    SPEED_BOOST("Speed Boost",2, 5),
    CLIMBING_ROPE("Climbing Rope", 1, 0),
    WATERPROOF_CAPE("Waterproof Cape", 1, 0),
    SILVER_FEATHER("silver Feather", 1, 0),
    WIND_CHARM("Wind Charm", 1, 0),
    LANTERN("Lantern", 1, 0),
    MOONSEED("Moonseed", 1, 0),
    
    // Optional bonus items
    RIVER_PEARL("River Pearl", 1, 3),
    TAILWIND_SEED("Tailwind Seed", 1, 3),
    GLOWCAP("Glowcap", 1, 3);

    private final int slots;
    private final String label;
    private final int minutesSaved;

    Item(String label, int slots, int minutesSaved) {
        this.slots = slots;
        this.label = label;
        this.minutesSaved = minutesSaved;
    }

    public int getSlots() {
        return slots;
    }
    
//    public String getLabel() {
//        return label;
//    }
    
    public int getMinutesSaved() {
        return minutesSaved;
    }
    
    public boolean isBonusItem()
    {
    	return this == RIVER_PEARL || this == TAILWIND_SEED || this == GLOWCAP;
    }
    
    @Override
    public String toString()
    {
    	return label;
    }
    
//    Item myItem = Item.GLOWCAP;
//    myItem.isBonusItem();
    
    
    
    
}
