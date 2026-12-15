package adventure;

import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/**
 * Demonstrates functional interfaces using Ember's adventure.
 */
public class FunctionalProgrammingDemo {

    /**
     * Runs the five functional interface examples.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        supplierExample();
        consumerExample();
        predicateExample();
        functionExample();
        unaryOperatorExample();
    }

    /**
     * Provides the starting time.
     */
    public static void supplierExample() {

        Supplier<Integer> startingTime = () -> 75;

        System.out.println("Supplier Example");
        System.out.println("Starting time: " + startingTime.get() + " minutes");
    }

    /**
     * Displays the locations Ember visits.
     */
    public static void consumerExample() {

        Consumer<String> visitLocation = location -> System.out.println("Ember is visiting " + location);

        System.out.println("\nConsumer Example");
        visitLocation.accept("River Gorge");
        visitLocation.accept("Cloud Ridge");
    }

    /**
     * Checks if there is enough space for a Speed Boost.
     */
    public static void predicateExample() {

        Predicate<Integer> canCarrySpeedBoost = freeSlots -> freeSlots >= 2;

        System.out.println("\nPredicate Example");
        System.out.println("2 free slots: " + canCarrySpeedBoost.test(2));
        System.out.println("1 free slot: " + canCarrySpeedBoost.test(1));
    }

    /**
     * Converts the remaining time into a message.
     */
    public static void functionExample() {

        Function<Integer, String> timeMessage = minutes -> "Ember has " + minutes + " minutes remaining.";

        System.out.println("\nFunction Example");
        System.out.println(timeMessage.apply(60));
    }

    /**
     * Reduces travel time using a Speed Boost.
     */
    public static void unaryOperatorExample() {

        UnaryOperator<Integer> speedBoost = minutes -> Math.max(0, minutes - 5);

        int originalTime = 15;
        int reducedTime = speedBoost.apply(originalTime);

        System.out.println("\nUnaryOperator Example");
        System.out.println("Original travel time: " + originalTime + " minutes");
        System.out.println("Reduced travel time: " + reducedTime + " minutes");
    }
}