import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Floor 2 Trial: The Shifting Labyrinth.
 * Extends {@link Tower} to participate polymorphically in the Tricky Tower game loop,
 * revealing disturbing Goblin reflections in the puddles as the player navigates the maze.
 */
public class Maze extends Tower {
    private int movement;
    private boolean reachedExit;

    // Sequence needed to reach exit.
    private final String[] requiredMoves = { "Forward", "Left", "Forward", "Right" };

    // Goblin reflection hints triggered on each successful step.
    private final String[] reflections = {
        "Your boot ripples a stagnant puddle—your reflection shows strangely long, dagger-pointed ears.",
        "Turning left past wet obsidian, a gaunt, olive-green face with glowing yellow eyes stares back.",
        "Moving forward under a low stone arch, your shadow looks hunched and long-armed with hooked claws.",
        "You turn right and escape the Labyrinth—yet your clawed hands tremble from what stared back in the dark."
    };

    // Tracks the moves made so far.
    private List<String> playerMoves;
    private Scanner scanner;

    /**
     * Constructs the Floor 2 Maze trial.
     */
    public Maze() {
        super(2, "The Shifting Labyrinth (Floor 2 Trial)");
        this.movement = 0;
        this.reachedExit = false;
        this.playerMoves = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void reset() {
        super.reset();
        this.movement = 0;
        this.reachedExit = false;
        this.playerMoves.clear();
    }

    @Override
    protected void onTrialDestroyed(Player player) {
        this.reachedExit = true;
        player.setFloor2MazeCleared(true);
        player.setGoblinStage(1);
        System.out.println("Invoking Law V, you smash right through the wet obsidian walls of the Labyrinth!");
        System.out.println("Jagged shards briefly reflect your pointed ears and glowing yellow eyes before falling dark.");
        System.out.println("The staircase to Floor 3 is now unlocked.");
    }

    @Override
    public boolean play(Player player, Scanner sharedScanner) {
        if (player.isFloor2MazeCleared()) {
            System.out.println("You have already escaped the Labyrinth. Ascend to Floor 3!");
            return true;
        }
        this.scanner = sharedScanner;
        System.out.println("\n=== " + roomName + " ===");
        System.out.println("Damp obsidian walls and stagnant puddles stretch ahead into the gloom...");
        mazeStart();

        if (reachedExit) {
            player.setFloor2MazeCleared(true);
            player.setGoblinStage(1);
            System.out.println("Floor 3 is now unlocked!");
        }
        return reachedExit;
    }

    /**
     * Starts and resets the maze loop until the player reaches the exit.
     *
     * @return total number of moves taken
     */
    public int mazeStart() {
        this.movement = 0;
        this.reachedExit = false;
        this.playerMoves.clear();

        System.out.println("Reach the exit by choosing the correct moves.");

        while (!reachedExit) {
            String move = promptForMove();
            if (move == null) {
                System.out.println("Invalid choice. Please try again.");
                continue;
            }
            String result = movement(move);
            System.out.println(result);
        }
        System.out.println("Congratulations! You have escaped.");
        return movement;
    }

    // Prompts the user to pick Forward, Left, or Right.
    private String promptForMove() {
        System.out.println();
        System.out.println("Which way do you want to move?");
        System.out.println("1 = Forward");
        System.out.println("2 = Left");
        System.out.println("3 = Right");
        System.out.print("Enter choice (1-3): ");

        String input = scanner.nextLine().trim();

        switch (input) {
            case "1": return "Forward";
            case "2": return "Left";
            case "3": return "Right";
            default: return null;
        }
    }

    /**
     * Evaluates a single step inside the maze and returns feedback with Goblin reflections.
     *
     * @param move direction chosen ("Forward", "Left", or "Right")
     * @return outcome message
     */
    public String movement(String move) {
        if (reachedExit) {
            return "You have already reached the exit.";
        }
        movement++;
        playerMoves.add(move);
        int index = playerMoves.size() - 1;

        if (index < requiredMoves.length && move.equals(requiredMoves[index])) {
            String reflection = reflections[index];
            if (playerMoves.size() == requiredMoves.length) {
                reachedExit = true;
                return "You reached the exit!\n" + reflection;
            }
            return "You move " + move + ", you must keep moving.\n[Reflection] " + reflection;
        } else {
            playerMoves.clear();
            return "You hit a wall of black obsidian where yellow eyes glare back. The maze has reset.";
        }
    }

    // Getters and Setters
    public int getMovement() {
        return movement;
    }

    public boolean isReachedExit() {
        return reachedExit;
    }

    public void setReachedExit(boolean reachedExit) {
        this.reachedExit = reachedExit;
    }

    public static void main(String[] args) {
        Maze maze = new Maze();
        maze.mazeStart();
    }
}