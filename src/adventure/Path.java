
package adventure;

// The three paths in Ember's journey
public enum Path {

    RIVER_GORGE("River Gorge", 16, Item.SILVER_FEATHER, Item.RIVER_PEARL, "I’m a smooth, round treasure made inside a shell. What am I?", "pearl"),
    CLOUD_RIDGE("Cloud Ridge", 8, Item.WIND_CHARM, Item.TAILWIND_SEED, "I’m moving force that fills a sail and pushes a boat forward. What am I?", "wind"),
    WHISPERING_FOREST("Whispering Forest", 12, Item.MOONSEED, Item.GLOWCAP, "I’m a tiny insect that glows at night. What am I?", "firefly");

	private final String label;
    private final int minutes;
    private final Item reward;
    private final Item bonus;
    private final String clue;
    private final String answer;
    

    Path(String label, int minutes, Item reward, Item bonus, String clue, String answer) {
    	this.label = label;
    	this.minutes = minutes;
    	this.reward = reward;
    	this.bonus = bonus;
    	this.clue = clue;
    	this.answer = answer;
    }
    
//    Path myPathy = Path.RIVER_GORGE;

    public int getMinutes() {
        return minutes;
    }

    public Item getReward() {
        return reward;
    }
    
    public Item getBonus() {
        return bonus;
    }
    
    public String getRClue() {
        return clue;
    }
    
    public boolean matchesAnswer(String guess)
    {
    	return guess != null && answer.equalsIgnoreCase(guess.trim());
    }
    
    @Override
    public String toString()
    {
    	return label;
    }
}
