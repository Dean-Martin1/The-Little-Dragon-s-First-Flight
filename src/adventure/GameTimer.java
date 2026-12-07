
package adventure;

/*
 * GameTimer uses the Singleton design pattern
 *
 * PERFORMANCE
 * Only one shared GameTimer object is created
 * getInstance() returns the existing object
 *
 * This avoids creating unnecessary timer objects
 * The memory saving is small in this game
 *
 * The main advantage is that all game classes
 * can share the same remaining time
 *
 * This code is for a single threaded game
 */
public final class GameTimer {

    // Create the single timer object
    private static final GameTimer INSTANCE = new GameTimer();

    private int minutesLeft = 75;

    // Private constructor
    private GameTimer() {
    }

    // Return the existing timer
    public static GameTimer getInstance() {
        return INSTANCE;
    }

    public int getMinutesLeft() {
        return minutesLeft;
    }
    
    public void reset()
    {
    	minutesLeft = 75;
    }

    // Deduct time from the timer
    public void spendMinutes(int minutes) {

        if (minutes < 0) {
            throw new IllegalArgumentException("Negative time");
        }

        if (minutes > minutesLeft) {
        	minutesLeft = 0;
        	
            throw new IllegalStateException("Time is up. Ember loses");
        }

        minutesLeft -= minutes;
    }
}
