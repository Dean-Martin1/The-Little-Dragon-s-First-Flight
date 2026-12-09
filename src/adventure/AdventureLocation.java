package adventure;

import java.util.Objects;

/**
 * Represents a location in Ember's adventure.
 */
public final class AdventureLocation implements Comparable<AdventureLocation> {

    private final String name;
    private final int routeOrder;

    /**
     * Creates a location.
     *
     * @param name the location name
     * @param routeOrder the order of the location
     */
    public AdventureLocation(String name, int routeOrder) {
        this.name = name;
        this.routeOrder = routeOrder;
    }

    /**
     * Gets the location name.
     *
     * @return the location name
     */
    public String getName() {
        return name;
    }

    /**
     * Compares locations by journey order and then by name.
     *
     * @param other the other location
     * @return the comparison result
     */
    @Override
    public int compareTo(AdventureLocation other) {

        // Comparable defines the default sorting order.
        int result = Integer.compare(this.routeOrder, other.routeOrder);

        if (result == 0) {
            return this.name.compareTo(other.name);
        }

        return result;
    }

    /**
     * Checks if two locations are equal.
     *
     * @param obj the other object
     * @return true if both locations are equal
     */
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof AdventureLocation)) {
            return false;
        }

        AdventureLocation other = (AdventureLocation) obj;

        return this.routeOrder == other.routeOrder && this.name.equals(other.name);
    }

    /**
     * Returns the hash code of the location.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, routeOrder);
    }

    /**
     * Returns the location name as text.
     *
     * @return the location name
     */
    @Override
    public String toString() {
        return name;
    }
}