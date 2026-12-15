package adventure;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.*;
import java.util.function.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Main application for The Little Dragon's First Flight.
 * Manages gameplay, player input, saving and leaderboards.
 */
public class AdventureDemo {

    private static final Logger log = LogManager.getLogger(AdventureDemo.class);

    private static final Scanner input = new Scanner(System.in);

    private static final GameTimer clock = GameTimer.getInstance();

    private static final SaveManager saves = new SaveManager();

    private static final GameDatabase db = new GameDatabase();

    private static final List<RunResult> results = new ArrayList<>();

    private static boolean connected;

    /**
     * Reads a complete line of player input.
     */
    private static String read(String prompt) {

        System.out.print(prompt);

        return input.nextLine().trim();
    }

    /**
     * Validates menu choices without deducting game time.
     */
    private static int number(String prompt, int min, int max) {

        while (true) {

            String text = read(prompt);

            if (text.matches("[0-9]")) {

                int value = Integer.parseInt(text);

                if (value >= min && value <= max) {

                    return value;
                }
            }

            System.out.println("Choose " + min + " to " + max + ".");
        }
    }

    /**
     * Starts the application and displays the main menu.
     */
    public static void main(String[] args) {

        System.out.println("==================================================");
        System.out.println("          THE LITTLE DRAGON'S FIRST FLIGHT");
        System.out.println("==================================================");

        // Get the greeting based on the current time and locale.

        Supplier<String> greeting = () -> EmberTimeMessages.getMessage(LocalTime.now(), Locale.getDefault());

        System.out.println(greeting.get());

        // Retrieve previous results from Derby.

        try {

            db.load(results);

            connected = true;

        } catch (SQLException e) {

            log.warn("Derby unavailable. Scores will last this session only. " + e.getMessage());
        }

        try {

            while (true) {

                System.out.println("\n==================================================");
                System.out.println("                    MAIN MENU");
                System.out.println("==================================================");

                System.out.println("1. New Game");
                System.out.println("2. Load Game");
                System.out.println("3. Multiplayer");
                System.out.println("4. Leaderboard");
                System.out.println("5. Player History");
                System.out.println("6. Adventure Guide");
                System.out.println("7. How to Play");
                System.out.println("0. Exit");

                System.out.println("==================================================");

                int choice = number("Enter your choice: ", 0, 7);

                try {

                    switch (choice) {

                        case 0:

                            System.out.println("Thank you for playing!");

                            return;

                        case 1:

                            newPlayer();

                            break;

                        case 2:

                            resume();

                            break;

                        case 3:

                            int count = number("Players (2-9): ", 2, 9);

                            for (int i = 1; i <= count; i++) {

                                System.out.println("Player " + i);

                                newPlayer();
                            }

                            rankings("");

                            break;

                        case 4:

                            rankings("");

                            break;

                        case 5:

                            rankings(read("Player name: "));

                            break;

                        case 6:

                            GameGuide.list();

                            int location = number("Select a location: ", 0, 4);

                            GameGuide.read(location);

                            if (location != 0) {
                                read("\nPress Enter to return to the main menu...");
                            }

                            break;

                        case 7:

                            rules();

                            break;
                    }

                } catch (IOException | ClassNotFoundException | IllegalArgumentException e) {

                    System.out.println("Could not complete action: " + e.getMessage());
                }
            }

        } catch (NoSuchElementException e) {

            System.out.println("Input closed.");

        } finally {

            saves.close();
        }
    }

    /**
     * Explains the game rules and objectives.
     */
    private static void rules() {

        System.out.println("\n==================================================");
        System.out.println("                   HOW TO PLAY");
        System.out.println("==================================================");

        System.out.println("Bring the Moonseed to the Village Beacon before 75 minutes run out.");

        System.out.println("Cross River Gorge, Cloud Ridge and Whispering Forest in order.");

        System.out.println("Three slots. Speed Boost takes two and launches you when activated.");

        System.out.println("One stop per path costs 2 minutes.");

        System.out.println("Searching once costs 1 minute.");

        System.out.println("A correct answer gives a 3-minute bonus.");

        System.out.println("Use a bonus before crossing.");

        System.out.println("Decisions cost 0, 7 or 15 extra minutes.");

        System.out.println("Backtracking costs the route's base time.");

        System.out.println("Read the Adventure Guide for equipment clues.");

        System.out.println("Each completed path replaces the latest automatic save.");

        System.out.println("Use manual saves for separate players.");
    }

    /**
     * Creates a new player and resets the timer.
     */
    private static void newPlayer() {

        String player = read("Player name: ");

        while (player.isEmpty() || player.length() > 40) {

            player = read("Enter 1 to 40 characters: ");
        }

        clock.reset();

        play(new Ember(player));
    }

    /**
     * Loads a saved game and prevents duplicate completed results.
     */
    private static void resume() throws IOException, ClassNotFoundException {

        Ember ember = saves.load(read("Full save path or Enter for latest autosave: "));

        for (RunResult result : results) {

            if (result.id.equals(ember.getId())) {

                System.out.println("This attempt is already finished.");

                return;
            }
        }

        play(ember);
    }

    /**
     * Converts equipment menu choices into Item enum values.
     */
    private static Item equipment(boolean camp) {

        Item[] items = {null, Item.CLIMBING_ROPE, Item.WATERPROOF_CAPE, Item.LANTERN, Item.SPEED_BOOST};

        System.out.println("0 None | 1 Rope | 2 Cape | 3 Lantern" + (camp ? " | 4 Speed Boost" : ""));

        return items[number("Item: ", 0, camp ? 4 : 3)];
    }

    /**
     * Runs an individual player's adventure.
     */
    private static void play(Ember ember) {

        log.info("Playing as " + ember.getPlayer());

        while (!ember.hasWon() && clock.getMinutesLeft() > 0) {

            System.out.println("\n--------------------------------------------------");

            ember.showStatus();

            System.out.println("--------------------------------------------------");

            boolean beacon = ember.current() == null;

            if (beacon) {

                System.out.println("5. Light the Village Beacon");
                System.out.println("7. Save Game");
                System.out.println("8. Performance Report");
                System.out.println("9. Save and Leave");
                System.out.println("0. Retire");

            } else {

                System.out.println("1. Pack or Remove Equipment at Camp");
                System.out.println("2. Use Speed Boost or Bonus Item");
                System.out.println("3. Visit Resupply Stop");
                System.out.println("4. Search for a Hidden Treasure");

                if (ember.ready()) {

                    System.out.println("5. Cross Path");

                } else {

                    System.out.println("5. Face Next Challenge");
                }

                System.out.println("6. Return to Camp");
                System.out.println("7. Save Game");
                System.out.println("8. Performance Report");
                System.out.println("9. Save and Leave");
                System.out.println("0. Retire");
            }

            int action = number("Enter your action: ", 0, 9);

            if (action == 0) {
                break;
            }

            if (beacon && action != 5 && action < 7) {

                System.out.println("Choose an available action.");

                continue;
            }

            try {

                switch (action) {

                    case 1:

                        Item item = equipment(true);

                        if (item != null) {

                            ember.pack(item);
                        }

                        break;

                    case 2:

                        ember.activate();

                        break;

                    case 3:

                        System.out.println("Leave which item?");

                        Item leave = equipment(false);

                        System.out.println("Take which item?");

                        ember.visitResupply(leave, equipment(false));

                        break;

                    case 4:

                        System.out.println("\nHIDDEN TREASURE");

                        System.out.println(ember.search());

                        ember.answer(read("Answer: "));

                        break;

                    case 5:

                        if (beacon) {

                            ember.lightBeacon();

                        } else if (!ember.ready()) {

                            System.out.println("\nA NEW CHALLENGE");

                            ember.showChallenge();

                            ember.decide(number("Decision: ", 1, 3));

                        } else {

                            ember.travel(ember.current());

                            saves.autosave(ember);
                        }

                        break;

                    case 6:

                        ember.returnToCamp(ember.getReturnPath());

                        break;

                    case 7:

                    case 9:

                        saves.save(ember, read("New full save path: "));

                        if (action == 9) {

                            return;
                        }

                        break;

                    case 8:

                        ember.report();

                        break;
                }

            } catch (IOException e) {

                System.out.println("Save failed. Use a new file in an existing folder. " + e.getMessage());

            } catch (IllegalArgumentException | IllegalStateException e) {

                System.out.println(e.getMessage());
            }
        }

        finish(ember);
    }

    /**
     * Determines the ending and stores the player's result.
     */
    private static void finish(Ember ember) {

        int time = clock.getMinutesLeft();

        String ending = "Retired";

        if (time == 0) {

            ending = "Lost in Darkness";

        } else if (ember.hasWon()) {

            if (time <= 5) {

                ending = "Last-Minute Rescue";

            } else if (ember.getScore() >= 450) {

                ending = "Legendary Dragon";

            } else {

                ending = "Village Hero";
            }
        }

        RunResult result = new RunResult(ember.getId(), ember.getPlayer(), ending, ember.getScore(), time, ember.getSolved(), ember.getWrong());

        int best = -1;

        // Find the player's previous highest winning score.

        for (RunResult old : results) {

            if (old.player.equalsIgnoreCase(result.player) && old.won()) {

                best = Math.max(best, old.score);
            }
        }

        System.out.println("\n==================================================");
        System.out.println("                  GAME RESULT");
        System.out.println("==================================================");

        ember.report();

        log.info(result.toString());

        if (best >= 0) {

            System.out.println("Previous winning best: " + best);
        }

        if (result.won() && result.score > best) {

            System.out.println("New personal best!");
        }

        results.add(result);

        if (connected) {

            try {

                db.save(result);

            } catch (SQLException e) {

                log.warn("Score kept in memory only. " + e.getMessage());
            }
        }
    }

    /**
     * Displays the leaderboard or a player's game history.
     */
    private static void rankings(String name) {

        // A HashSet stores unique player names.

        Set<String> players = new HashSet<>();

        // A HashMap stores each player's best result.

        Map<String, RunResult> best = new HashMap<>();

        List<RunResult> rows = new ArrayList<>();

        // Use lowercase names to avoid duplicate player records.

        Function<RunResult, String> key = row -> row.player.toLowerCase(Locale.ROOT);

        for (RunResult row : results) {

            String player = key.apply(row);

            players.add(player);

            if (!best.containsKey(player) || row.compareTo(best.get(player)) < 0) {

                best.put(player, row);
            }

            if (row.player.equalsIgnoreCase(name)) {

                rows.add(row);
            }
        }

        if (name.isEmpty()) {

            rows.addAll(best.values());
        }

        if (rows.isEmpty()) {

            System.out.println("No records found.");

            return;
        }

        System.out.println("\n==================================================");
        System.out.println("                PLAYER RESULTS");
        System.out.println("==================================================");

        System.out.println("Players in database/session: " + players.size());

        System.out.println("1. Sort by ranking");
        System.out.println("2. Sort by player name");
        System.out.println("3. Sort by remaining time");

        int order = number("Select sorting method: ", 1, 3);

        /*
         * Comparable defines the default sorting order
         * inside the RunResult class.
         *
         * Comparator provides different sorting orders
         * without changing the RunResult class.
         */

        Comparator<RunResult> byName = (a, b) -> a.player.compareToIgnoreCase(b.player);

        Comparator<RunResult> byTime = (a, b) -> Integer.compare(b.minutes, a.minutes);

        if (order == 1) {

            Collections.sort(rows);
        }

        if (order == 2) {

            Collections.sort(rows, byName);
        }

        if (order == 3) {

            Collections.sort(rows, byTime);
        }

        // Display each player's result.

        Consumer<RunResult> print = row -> System.out.println(row);

        rows.forEach(print);
    }
}