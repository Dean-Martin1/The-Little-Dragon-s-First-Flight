package adventure;

/**
 * Stores an immutable result for a completed game attempt.
 */
public final class RunResult implements Comparable<RunResult> {

    public final String id;
    public final String player;
    public final String ending;

    public final int score;
    public final int minutes;
    public final int correct;
    public final int wrong;

    /**
     * Creates a result from a completed game or database record.
     */
    public RunResult(String id, String player, String ending, int score, int minutes, int correct, int wrong) {

        this.id = id;
        this.player = player;
        this.ending = ending;
        this.score = score;
        this.minutes = minutes;
        this.correct = correct;
        this.wrong = wrong;
    }

    /**
     * Checks whether the player completed the adventure successfully.
     */
    public boolean won() {

        return !ending.equals("Lost in Darkness") && !ending.equals("Retired");
    }

    /**
     * Comparable defines the default ranking order.
     * Winners are ranked first, followed by score and remaining time.
     */
    @Override
    public int compareTo(RunResult other) {

        int order = Boolean.compare(other.won(), won());

        if (order == 0) {

            order = Integer.compare(other.score, score);
        }

        if (order == 0) {

            order = Integer.compare(other.minutes, minutes);
        }

        return order;
    }

    /**
     * Returns the formatted leaderboard result.
     */
    @Override
    public String toString() {

        return player + " | " + ending + " | " + score + " pts | " + minutes + " min left | Correct " + correct + " | Wrong " + wrong;
    }
}