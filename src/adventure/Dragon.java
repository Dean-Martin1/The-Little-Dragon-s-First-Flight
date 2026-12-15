package adventure;

import java.io.Serializable;

/**
 * Represents the common identity and behaviour of a dragon.
 */
public abstract class Dragon implements Serializable {

    private static final long serialVersionUID = 1L;

    protected final String name;

    /**
     * Creates a dragon with a name.
     */
    protected Dragon(String name) {
        this.name = name;
    }

    /**
     * Returns the dragon's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Allows each dragon to provide its own status display.
     */
    public abstract void showStatus();
}