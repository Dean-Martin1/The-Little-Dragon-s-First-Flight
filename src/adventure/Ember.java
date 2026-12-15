package adventure;

import java.io.Serializable;
import java.util.Random;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

/**
 * Represents Ember and manages the player's adventure,
 * backpack, challenges, rewards and score.
 */
public class Ember extends Dragon implements ExplorationActions {

    private static final long serialVersionUID = 1L;

    private static final GameTimer clock = GameTimer.getInstance();

    private final Backpack bag = new Backpack();

    private final String id = UUID.randomUUID().toString();

    private final String player;

    private final int[] points = new int[3];

    private final int[] puzzles = new int[3];

    private final int[] scenes = new int[6];

    private final int[] shifts = new int[6];

    private int index;
    private int stage;
    private int spent;
    private int solved;
    private int wrong;
    private int delays;

    private boolean boosted;
    private boolean bonusUsed;
    private boolean searched;
    private boolean stopped;
    private boolean won;
    private boolean waiting;

    private Path returnRoute;

    /**
     * Creates Ember and randomly selects the challenges.
     * The selections are saved with the player's progress.
     */
    public Ember(String player) {

        super("Ember");

        this.player = player;

        Random random = new Random();

        // Select one riddle from each group of ten.

        for (int i = 0; i < 3; i++) {
            puzzles[i] = i * 10 + random.nextInt(10);
        }

        // Select one challenge from each group of two.

        for (int i = 0; i < 6; i++) {

            scenes[i] = i * 2 + random.nextInt(2);

            shifts[i] = random.nextInt(3);
        }
    }

    /**
     * Returns the unique game attempt ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the player's name.
     */
    public String getPlayer() {
        return player;
    }

    /**
     * Returns the total score of all completed paths.
     */
    public int getScore() {
        return points[0] + points[1] + points[2];
    }

    /**
     * Returns the number of correctly answered riddles.
     */
    public int getSolved() {
        return solved;
    }

    /**
     * Returns the number of incorrectly answered riddles.
     */
    public int getWrong() {
        return wrong;
    }

    /**
     * Checks whether Ember has won the game.
     */
    public boolean hasWon() {
        return won;
    }

    /**
     * Returns the current path or null at the Village Beacon.
     */
    public Path current() {

        if (index == 3) {
            return null;
        }

        return Path.values()[index];
    }

    /**
     * Checks a game condition and prevents invalid actions.
     */
    private void check(boolean valid, String message) {

        if (!valid) {
            throw new IllegalStateException(message);
        }
    }

    /**
     * Checks whether Ember can continue exploring.
     */
    private void onJourney() {

        check(current() != null && clock.getMinutesLeft() > 0, "No active path.");
    }

    /**
     * Deducts time and records the actual path duration.
     */
    private void spend(int minutes) {

        onJourney();

        check(!bag.has(Item.SPEED_BOOST), "Use the boost before departure.");

        returnRoute = current();

        clock.spendMinutes(minutes);

        spent += minutes;
    }

    /**
     * Checks whether an item is ordinary equipment.
     */
    private boolean ordinary(Item item) {

        return item == Item.CLIMBING_ROPE || item == Item.WATERPROOF_CAPE || item == Item.LANTERN;
    }

    /**
     * Collects equipment at Camp.
     */
    @Override
    public void collectItem(Item item) {

        onJourney();

        check(returnRoute == null, "You can pack only at Camp.");

        if (item == Item.SPEED_BOOST) {

            check(index == 0 && !boosted && spent == 0, "Boost available only at the start.");

        } else {

            check(ordinary(item), "That item must be earned.");
        }

        bag.add(item);
    }

    /**
     * Packs equipment or leaves existing equipment at Camp.
     */
    public void pack(Item item) {

        onJourney();

        check(returnRoute == null, "Return to Camp or use a supply stop.");

        if (ordinary(item) && bag.has(item)) {

            bag.remove(item);

        } else {

            collectItem(item);
        }
    }

    /**
     * Uses the Speed Boost, a bonus item or the Moonseed.
     */
    @Override
    public void useItem(Item item) {

        check(clock.getMinutesLeft() > 0 && bag.has(item), "You do not carry that item.");

        if (item == Item.SPEED_BOOST && index == 0 && returnRoute == null) {

            boosted = true;

            returnRoute = current();

            System.out.println("Ember takes off! Two slots freed. First crossing saves 5 minutes.");

        } else if (current() != null && item == current().getBonus()) {

            bonusUsed = true;

            System.out.println(item + " activated. This crossing saves 3 minutes.");

        } else if (current() == null && item == Item.MOONSEED) {

            won = true;

        } else {

            throw new IllegalStateException("You cannot use that item here.");
        }

        bag.remove(item);
    }

    /**
     * Activates the available special item.
     */
    public void activate() {

        onJourney();

        if (bag.has(Item.SPEED_BOOST)) {

            useItem(Item.SPEED_BOOST);

        } else {

            useItem(current().getBonus());
        }
    }

    /**
     * Collects equipment without leaving another item.
     */
    @Override
    public void visitResupply(Item take) {

        visitResupply(null, take);
    }

    /**
     * Exchanges equipment during a single resupply visit.
     */
    public void visitResupply(Item leave, Item take) {

        onJourney();

        check(!stopped, "This stop was already used.");

        if (leave == null && take == null) {
            return;
        }

        if (leave != null) {
            check(ordinary(leave) && bag.has(leave), "Choose equipment you carry.");
        }

        if (take != null) {
            check(ordinary(take) && !bag.has(take), "Choose different equipment.");
        }

        check(leave != null || bag.free() > 0, "Leave an item first.");

        spend(2);

        if (leave != null) {
            bag.remove(leave);
        }

        if (take != null) {
            bag.add(take);
        }

        stopped = true;

        System.out.println("Supply stop used. Two minutes spent.");
    }

    /**
     * Searches for an optional bonus item.
     */
    public String search() {

        onJourney();

        check(!searched, "You already searched here.");

        check(bag.free() > 0, "You need one empty slot.");

        spend(1);

        searched = true;

        waiting = true;

        return Challenges.question(puzzles[index]);
    }

    /**
     * Checks the answer and awards the bonus item.
     */
    public void answer(String guess) {

        check(waiting, "Search before answering.");

        waiting = false;

        if (Challenges.correct(puzzles[index], guess)) {

            solved++;

            bag.add(current().getBonus());

            System.out.println("Found " + current().getBonus() + "! Choose 2 to use it.");

        } else {

            wrong++;

            System.out.println("The treasure vanished. No second attempt.");
        }
    }

    /**
     * Checks the equipment required for the current path.
     */
    private void checkGear() {

        onJourney();

        Path path = current();

        check(!bag.has(path.getBonus()), "Use the bonus first to free its slot.");

        spend(0);

        if (path == Path.RIVER_GORGE && (!bag.has(Item.CLIMBING_ROPE) || !bag.has(Item.WATERPROOF_CAPE) || bag.free() == 0)) {

            spend(3);

            throw new IllegalStateException("Lost 3 minutes. You need Rope, Cape and one empty slot.");
        }

        if (path == Path.CLOUD_RIDGE) {

            check(bag.has(Item.SILVER_FEATHER), "Silver Feather needed.");
        }

        if (path == Path.WHISPERING_FOREST) {

            check(bag.has(Item.WIND_CHARM), "Wind Charm needed.");
        }
    }

    /**
     * Displays the next randomly selected challenge.
     */
    public void showChallenge() {

        checkGear();

        check(stage < 2, "Ready to cross.");

        int number = index * 2 + stage;

        Challenges.show(scenes[number], shifts[number]);
    }

    /**
     * Processes the player's decision and applies its penalty.
     */
    public void decide(int choice) {

        onJourney();

        check(stage < 2, "Both decisions are complete.");

        int cost = Challenges.delay(choice, shifts[index * 2 + stage]);

        if (cost == 0) {

            System.out.println("Clear passage!");

        } else {

            System.out.println("Detour! Lost " + cost + " minutes.");
        }

        spend(cost);

        delays += cost;

        stage++;
    }

    /**
     * Checks whether both challenges have been completed.
     */
    public boolean ready() {

        return stage == 2;
    }

    /**
     * Completes a path, consumes crossing items,
     * awards points and prepares the next path.
     */
    @Override
    public void travel(Path path) {

        onJourney();

        check(path == current() && ready(), "Complete both decisions in order.");

        checkGear();

        // Apply the Speed Boost to the travel time.

        UnaryOperator<Integer> boost = minutes -> minutes - Item.SPEED_BOOST.getMinutesSaved();

        int cost = path.getMinutes();

        if (boosted) {
            cost = boost.apply(cost);
        }

        if (bonusUsed) {
            cost -= path.getBonus().getMinutesSaved();
        }

        if (path == Path.WHISPERING_FOREST && !bag.has(Item.LANTERN)) {

            System.out.println("Dark trail without a Lantern. Lost 2 minutes.");

            cost += 2;
        }

        spend(cost);

        // Consume the required crossing items.

        if (path == Path.CLOUD_RIDGE) {
            bag.remove(Item.SILVER_FEATHER);
        }

        if (path == Path.WHISPERING_FOREST) {
            bag.remove(Item.WIND_CHARM);
        }

        bag.add(path.getReward());

        points[index] = path.calculateScore(spent);

        System.out.println(path + " completed in " + spent + " min. Points earned: " + points[index]);

        System.out.println("Found " + path.getReward());

        // Prepare the next path.

        index++;

        stage = 0;

        spent = 0;

        boosted = false;
        bonusUsed = false;
        searched = false;
        stopped = false;
    }

    /**
     * Returns the route Ember is currently standing on.
     */
    public Path getReturnPath() {

        return returnRoute;
    }

    /**
     * Returns Ember to Camp and deducts the travel cost.
     */
    @Override
    public void returnToCamp(Path path) {

        onJourney();

        check(path != null && path == returnRoute, "Already at Camp.");

        clock.spendMinutes(path.getMinutes());

        if (path == current()) {

            spent += path.getMinutes();
        }

        returnRoute = null;

        System.out.println("Back at Camp. Spent " + path.getMinutes() + " minutes.");
    }

    /**
     * Lights the Village Beacon using the Moonseed.
     */
    @Override
    public boolean lightBeacon() {

        if (current() != null || !bag.has(Item.MOONSEED) || clock.getMinutesLeft() == 0) {

            return false;
        }

        useItem(Item.MOONSEED);

        System.out.println("Light spreads across the valley. The village is safe!");

        return true;
    }

    /**
     * Displays the player's current progress.
     */
    @Override
    public void showStatus() {

        String location = "Camp";

        if (returnRoute != null) {
            location = returnRoute.toString();
        }

        if (current() == null) {
            location = "Village Beacon";
        }

        System.out.println("\n" + player + " | " + name + " at " + location + " | " + clock.getMinutesLeft() + " min | " + getScore() + " pts");

        System.out.println("Bag: " + bag);

        if (current() != null) {

            System.out.println("Next: " + current() + " | Decisions: " + stage + "/2 | Spent: " + spent + " min");

            System.out.println("Stop used: " + stopped + " | Searched: " + searched + " | Boost: " + boosted + " | Bonus: " + bonusUsed);
        }
    }

    /**
     * Displays the score breakdown and puzzle performance.
     */
    public void report() {

        for (int i = 0; i < index; i++) {

            System.out.println(Path.values()[i] + " = " + points[i] + " points");
        }

        System.out.println("Correct: " + solved + " | Wrong: " + wrong + " | Decision delays: " + delays + " min");
    }

    /**
     * Represents Ember's private three-slot backpack.
     * Each Ember object owns a separate backpack.
     */
    private class Backpack implements Serializable {

        private static final long serialVersionUID = 1L;

        private final Item[] slots = new Item[3];

        /**
         * Counts the empty backpack slots.
         */
        int free() {

            int count = 0;

            for (Item slot : slots) {

                if (slot == null) {
                    count++;
                }
            }

            return count;
        }

        /**
         * Checks whether the backpack contains an item.
         */
        boolean has(Item item) {

            for (Item slot : slots) {

                if (slot != null && slot == item) {
                    return true;
                }
            }

            return false;
        }

        /**
         * Adds an item after checking the available capacity.
         */
        void add(Item item) {

        	// Check whether the item fits in the backpack.

            Predicate<Item> fits = value -> free() >= value.getSlots();

            check(!has(item) && fits.test(item), "Duplicate item or insufficient space.");

            int needed = item.getSlots();

            for (int i = 0; i < slots.length && needed > 0; i++) {

                if (slots[i] == null) {

                    slots[i] = item;

                    needed--;
                }
            }
        }

        /**
         * Releases every slot occupied by an item.
         */
        void remove(Item item) {

            for (int i = 0; i < slots.length; i++) {

                if (slots[i] == item) {
                    slots[i] = null;
                }
            }
        }

        /**
         * Returns the contents of the backpack.
         */
        @Override
        public String toString() {

            String text = "";

            for (Item item : slots) {

                text += "[" + (item == null ? "Empty" : item) + "] ";
            }

            return text;
        }
    }
}