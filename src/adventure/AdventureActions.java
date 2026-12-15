package adventure;

/**
 * Defines four basic actions shared by adventure characters.
 */
public interface AdventureActions {

    /**
     * Collects equipment.
     */
    void collectItem(Item item);

    /**
     * Uses an item carried by the character.
     */
    void useItem(Item item);

    /**
     * Completes a selected path.
     */
    void travel(Path path);

    /**
     * Displays the character's current status.
     */
    void showStatus();
}