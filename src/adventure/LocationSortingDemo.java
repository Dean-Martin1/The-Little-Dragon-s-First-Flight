package adventure;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;

/**
 * Demonstrates sorting locations using a Set and a Map.
 */
public class LocationSortingDemo {

    /**
     * Prevents creating objects of this class.
     */
    private LocationSortingDemo() {
    }

    /**
     * Runs the sorting examples.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        showLocations();
    }

    /**
     * Stores and sorts adventure locations.
     */
    public static void showLocations() {

        AdventureLocation camp = new AdventureLocation("Camp", 1);

        AdventureLocation river = new AdventureLocation("River Gorge", 2);

        AdventureLocation cloud = new AdventureLocation("Cloud Ridge", 3);

        AdventureLocation forest = new AdventureLocation("Whispering Forest", 4);

        AdventureLocation village = new AdventureLocation("Village Beacon", 5);


     // HashSet stores unique objects without duplicates.

        Set<AdventureLocation> locations = new HashSet<>();

        locations.add(forest);
        locations.add(village);
        locations.add(cloud);
        locations.add(camp);
        locations.add(river);


        // Try to add a duplicate location

        boolean added = locations.add(new AdventureLocation("River Gorge", 2));

        System.out.println("HashSet");

        System.out.println("Duplicate added: " + added);

        System.out.println("Unique locations: "+ locations.size());


        // Converts the Set to a List because
        // Collections.sort() requires a List

        List<AdventureLocation> sortedLocations =
                new ArrayList<>(locations);


        // Comparable - sorts by journey order

        Collections.sort(sortedLocations);

        System.out.println("\nLocations sorted by journey order:");

        for (AdventureLocation location : sortedLocations) {

            System.out.println(location);
        }


	     // HashMap stores key-value pairs.
	     // The location is the key and the description is the value..

        Map<AdventureLocation, String> descriptions = new HashMap<>();

        descriptions.put(village, "Deliver the Moonseed.");

        descriptions.put(forest, "Explore the forest.");

        descriptions.put(camp, "Prepare for the flight.");

        descriptions.put(cloud, "Fly across the ridge.");

        descriptions.put(river, "Cross the river gorge.");


        // Copy the keys into an ArrayList for sorting.

        List<AdventureLocation> sortedKeys =
                new ArrayList<>(descriptions.keySet());


        // Comparator - sorts locations by name

        Collections.sort(sortedKeys,new LocationNameComparator());

        System.out.println("\nMap locations sorted by name:");

        for (AdventureLocation location : sortedKeys) {

            System.out.println(location + " - "+ descriptions.get(location));
        }
    }
}