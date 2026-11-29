import java.util.Scanner;

/**
 * Abstraction contract for every playable room or trial inside Tricky Tower.
 * Implemented by {@link Tower} and inherited by all concrete floor classes
 * ({@link Library}, {@link Exam}, {@link Maze}, {@link CoinFlip}, and {@link GameLoreQuiz}).
 */
public interface Playable {

    /**
     * Runs the interactive sequence for this room or trial.
     *
     * @param player  the active player state
     * @param scanner shared console input scanner
     * @return true if the trial or interaction succeeded/completed, false otherwise
     */
    boolean play(Player player, Scanner scanner);

    /**
     * Returns the display name of this room or trial.
     *
     * @return descriptive room title
     */
    String getRoomName();

    /**
     * Returns the 1-based floor number where this room or trial resides.
     *
     * @return floor number (1-4)
     */
    int getFloorNumber();

    /**
     * Resets this room or trial back to its initial state.
     */
    void reset();
}