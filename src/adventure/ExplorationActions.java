package adventure;

/**
 * Adds exploration actions to the basic adventure actions.
 */
public interface ExplorationActions extends AdventureActions {

    /**
     * Collects an item from a resupply stop.
     */
    void visitResupply(Item supply);

    /**
     * Returns the character to Camp.
     */
    void returnToCamp(Path path);

    /**
     * Attempts to light the Village Beacon.
     */
    boolean lightBeacon();
}