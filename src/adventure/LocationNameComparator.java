package adventure;

import java.util.Comparator;

/**
 * Sorts locations by their names.
 */
public class LocationNameComparator
        implements Comparator<AdventureLocation> {

    /**
     * Creates a location name comparator.
     */
    public LocationNameComparator() {
    }

    /**
     * Compares the names of two locations.
     *
     * @param the first location
     * @param the second location
     * @return the comparison result
     */
    @Override
    public int compare(AdventureLocation first,
                       AdventureLocation second) {

        // Comparable defines the default sorting order.
        // Comparator provides a different sorting order.
        // Here the locations are sorted by name.

        return first.getName().compareTo(second.getName());
    }
}