
package adventure;

// This interface extends another interface
public interface ExplorationActions extends AdventureActions {

    void visitResupply(Item supply);

    void returnToCamp(Path path);

    boolean lightBeacon();
}
