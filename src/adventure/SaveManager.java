package adventure;

import java.io.*;
import java.nio.file.*;
import java.util.concurrent.*;

/**
 * Saves and loads game progress using serialization.
 * A background thread handles automatic saves.
 */
public class SaveManager {

    private final ExecutorService worker = Executors.newSingleThreadExecutor();

    private final java.nio.file.Path auto = Paths.get("EmberAuto", "latest.sav");

    private Future<?> pending;

    /**
     * Converts the current game and remaining time into bytes.
     * This captures the progress before the background task begins.
     */
    private byte[] snapshot(Ember ember) throws IOException {

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();

        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {

            out.writeInt(GameTimer.getInstance().getMinutesLeft());

            out.writeObject(ember);
        }

        return bytes.toByteArray();
    }

    /**
     * Saves the game to a new location selected by the player.
     */
    public void save(Ember ember, String file) throws IOException {

        java.nio.file.Path path = Paths.get(file).normalize();

        if (!path.isAbsolute()) {

            throw new IOException("Enter a full file path.");
        }

        if (path.equals(auto.toAbsolutePath())) {

            throw new IOException("Choose a separate manual save.");
        }

        Files.write(path, snapshot(ember), StandardOpenOption.CREATE_NEW);

        System.out.println("Saved " + path + " | " + Files.size(path) + " bytes");
    }

    /**
     * Saves a copy of the game using a background thread.
     * The player can continue while the file is being written.
     */
    public void autosave(Ember ember) throws IOException {

        byte[] bytes = snapshot(ember);

        pending = worker.submit(() -> {

            try {

                Files.createDirectories(auto.getParent());

                java.nio.file.Path temp = Files.createTempFile(auto.getParent(), "flight", ".tmp");

                try {

                    Files.write(temp, bytes);

                    Files.move(temp, auto, StandardCopyOption.REPLACE_EXISTING);

                } finally {

                    Files.deleteIfExists(temp);
                }

                System.out.println("\nAutosaved " + Files.size(auto) + " bytes.");

            } catch (IOException e) {

                System.out.println("Autosave failed: " + e.getMessage());
            }
        });
    }

    /**
     * Loads a saved game and restores the shared timer.
     * An empty file name selects the latest automatic save.
     */
    public Ember load(String file) throws IOException, ClassNotFoundException {

        // Wait for any pending automatic save to finish.

        if (pending != null) {

            try {

                pending.get();

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                throw new IOException("Loading interrupted.", e);

            } catch (ExecutionException e) {

                throw new IOException("Checkpoint failed.", e);
            }
        }

        java.nio.file.Path path = file.isBlank() ? auto : Paths.get(file);

        if (Files.size(path) > 64000) {

            throw new IOException("Invalid save size.");
        }

        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {

        	// Allow only the classes used by the game.

            String allowed = "maxdepth=10;maxarray=32;maxrefs=100;adventure.Ember;adventure.Dragon;adventure.Ember$Backpack;adventure.Item;adventure.Path;java.lang.Enum;!*";

            in.setObjectInputFilter(ObjectInputFilter.Config.createFilter(allowed));

            int minutes = in.readInt();

            Object data = in.readObject();

            if (!(data instanceof Ember)) {

                throw new IOException("Invalid save.");
            }

            GameTimer.getInstance().restore(minutes);

            return (Ember) data;
        }
    }

    /**
     * Allows queued automatic saves to finish before exiting.
     */
    public void close() {

        worker.shutdown();
    }
}