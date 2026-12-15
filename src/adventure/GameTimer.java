package adventure;

/**
 * Manages the remaining time using the Singleton design pattern.
 * A single timer is shared throughout the game.
 * This avoids creating unnecessary timer objects and ensures
 * that all game actions use the same remaining time.
 */
public final class GameTimer {

    private static final GameTimer INSTANCE = new GameTimer();

    private int minutesLeft = 75;

    /**
     * Prevents other classes from creating additional timers.
     */
    private GameTimer() {
    }

    /**
     * Returns the shared timer.
     */
    public static GameTimer getInstance() {
        return INSTANCE;
    }

    /**
     * Resets the timer for a new player.
     */
    public void reset() {
        minutesLeft = 75;
    }

    /**
     * Returns the remaining game time.
     */
    public int getMinutesLeft() {
        return minutesLeft;
    }

    /**
     * Restores the remaining time from a saved game.
     */
    public void restore(int minutes) {

        if (minutes < 1 || minutes > 75) {
            throw new IllegalArgumentException("Invalid saved time.");
        }

        minutesLeft = minutes;
    }

    /**
     * Deducts the time spent on a game action.
     */
    public void spendMinutes(int minutes) {

        if (minutes < 0) {
            throw new IllegalArgumentException("Invalid time cost.");
        }

        minutesLeft = Math.max(0, minutesLeft - minutes);

        if (minutesLeft == 0) {
            throw new IllegalStateException("Sunset! The beacon is still dark.");
        }
    }
}