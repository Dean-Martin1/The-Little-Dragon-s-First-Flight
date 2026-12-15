package adventure;

/**
 * Represents the three paths in Ember's journey.
 */
public enum Path {

    RIVER_GORGE("River Gorge", 16, 20, Item.SILVER_FEATHER, Item.RIVER_PEARL),

    CLOUD_RIDGE("Cloud Ridge", 8, 30, Item.WIND_CHARM, Item.TAILWIND_SEED),

    WHISPERING_FOREST("Whispering Forest", 12, 40, Item.MOONSEED, Item.GLOWCAP);

    private final String label;
    private final int minutes;
    private final int difficulty;
    private final Item reward;
    private final Item bonus;

    /**
     * Creates a path with its target time, difficulty and rewards.
     */
    Path(String label, int minutes, int difficulty, Item reward, Item bonus) {

        this.label = label;
        this.minutes = minutes;
        this.difficulty = difficulty;
        this.reward = reward;
        this.bonus = bonus;
    }

    /**
     * Returns the target completion time.
     */
    public int getMinutes() {
        return minutes;
    }

    /**
     * Returns the reward for completing the path.
     */
    public Item getReward() {
        return reward;
    }

    /**
     * Returns the optional bonus item.
     */
    public Item getBonus() {
        return bonus;
    }

    /**
     * Calculates the path score using the actual completion time.
     */
    public int calculateScore(int actual) {
        return Math.max(0, 100 + (minutes - actual) * 10 + difficulty);
    }

    /**
     * Returns the path name.
     */
    @Override
    public String toString() {
        return label;
    }
}