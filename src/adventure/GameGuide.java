package adventure;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

/**
 * Provides adventure information and demonstrates
 * Java NIO directory and file operations.
 */
public class GameGuide {

    private static final java.nio.file.Path root = Paths.get("GameData");

    private static final java.nio.file.Path folder = root.resolve("Adventure/World/Locations");

    private static final String[] names = {
        "RiverGorge.txt",
        "CloudRidge.txt",
        "WhisperingForest.txt",
        "VillageBeacon.txt"
    };

    private static final String[] locations = {
        "River Gorge",
        "Cloud Ridge",
        "Whispering Forest",
        "Village Beacon"
    };

    private static final String[] stories = {

        """
        A powerful river separates Ember from the
        mountains beyond.

        The wooden bridge has collapsed, leaving steep
        rocky walls covered by a powerful waterfall.

        A mysterious silver object glows on the
        opposite side.

        --------------------------------------------------

        Target Time       16 minutes
        Difficulty        Moderate
        Hidden Treasure   River Pearl

        --------------------------------------------------

        TRAVELLER'S ADVICE

        Something strong enough to climb the rocks
        and something to protect Ember from water
        may prove useful.

        Remember to leave space for a discovery.
        """,

        """
        Enormous mountains rise above the clouds.

        Powerful winds sweep across the narrow ridge.
        Ember's young wings struggle against the storm.

        An ancient message is carved into a nearby rock.

        "Only those carrying the gift of the silver
        bird may ride the mountain winds."

        --------------------------------------------------

        Target Time       8 minutes
        Difficulty        Difficult
        Hidden Treasure   Tailwind Seed

        --------------------------------------------------

        TRAVELLER'S ADVICE

        The discovery made at River Gorge may hold
        the secret to crossing these mountains.
        """,

        """
        Darkness surrounds the ancient forest.

        Mysterious voices whisper from behind the trees,
        attempting to lead travellers away from safety.

        A forgotten wooden sign stands nearby.

        "Trust the direction of the enchanted wind."

        --------------------------------------------------

        Target Time       12 minutes
        Difficulty        Very Difficult
        Hidden Treasure   Glowcap

        --------------------------------------------------

        TRAVELLER'S ADVICE

        A source of light could save valuable time.

        The treasure from Cloud Ridge may reveal
        the correct direction.
        """,

        """
        The village stands silent beneath the fading sky.

        The ancient beacon has lost its magical light.

        At the centre of the beacon is a small opening
        shaped like a glowing seed.

        The villagers are waiting for a hero.

        --------------------------------------------------

        OBJECTIVE

        Restore the magical light before sunset.

        --------------------------------------------------

        TRAVELLER'S ADVICE

        The final gift of the Whispering Forest
        holds the power to save the village.
        """
    };

    /**
     * Creates the required directories and adventure files.
     */
    private static void createFiles() throws IOException {

        Files.createDirectories(folder);

        for (int i = 0; i < names.length; i++) {

            java.nio.file.Path file = folder.resolve(names[i]);

            if (Files.notExists(file)) {
                Files.writeString(file, stories[i]);
            }
        }
    }

    /**
     * Displays the adventure guide to the player.
     */
    public static void list() throws IOException {

        createFiles();

        System.out.println("\n==================================================");
        System.out.println("                ADVENTURE GUIDE");
        System.out.println("==================================================");

        System.out.println("\nExplore the ancient lands of Ember's journey.\n");

        for (int i = 0; i < locations.length; i++) {

            System.out.println((i + 1) + ". " + locations[i]);
        }

        System.out.println("0. Return to Main Menu");

        System.out.println("\n==================================================");
    }

    /**
     * Displays information about a selected location.
     */
    public static void read(int choice) throws IOException {

        if (choice == 0) {
            return;
        }

        if (choice < 1 || choice > 4) {
            throw new IllegalArgumentException("Invalid location.");
        }

        createFiles();

        java.nio.file.Path file = folder.resolve(names[choice - 1]);

        System.out.println("\n==================================================");

        System.out.println("               " + locations[choice - 1].toUpperCase());

        System.out.println("==================================================\n");

        System.out.println(Files.readString(file));

        System.out.println("==================================================");
    }

    /**
     * Demonstrates the directory operations required
     * for the Java NIO assignment.
     */
    public static void main(String[] args) {

        try {

            createFiles();

            System.out.println("Directory Traversal");

            try (Stream<java.nio.file.Path> files = Files.walk(root)) {

                for (java.nio.file.Path file : files.toList()) {

                    if (Files.isRegularFile(file)) {

                        System.out.println(file.getFileName() + " - " + Files.size(file) + " bytes");
                    }
                }
            }

            System.out.println("\nSubdirectory Contents");

            try (Stream<java.nio.file.Path> files = Files.list(folder)) {

                files.forEach(file -> System.out.println(file.getFileName()));
            }

            System.out.println("\nSelected File Contents");

            System.out.println(Files.readString(folder.resolve(names[0])));

        } catch (IOException e) {

            System.out.println("Unable to access files: " + e.getMessage());
        }
    }
}