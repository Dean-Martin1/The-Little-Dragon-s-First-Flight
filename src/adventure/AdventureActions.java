package adventure;

//Interface containing four game actions
public interface AdventureActions {
	
	// Put an item into Ember's backback
	void collectItem(Item item);
	
	// Use an item during the adventure
	void useItem(Item item);
	
	// Travel through a game path
	void travel(Path path);
	
	// Display the current status of Ember
	void showStatus();

}