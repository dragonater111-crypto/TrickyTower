import java.util.Scanner;

/**
 * Main game controller and entry point for Tricky Tower.
 * Demonstrates runtime polymorphism by managing {@link Exam}, {@link Maze},
 * {@link CoinFlip}, and {@link GameLoreQuiz} through a unified {@link Tower}
 * array (backed by the {@link Playable} interface), alongside {@link Library}.
 */
public class TrickyTower {
    private final Player player;
    private final Library library;
    private final Tower[] trials;
    private final Scanner scanner;

    /**
     * Initializes the player, the Floor 1 Library, and all four polymorphic floor trials.
     */
    public TrickyTower() {
        this.player = new Player("Wanderer");
        this.library = new Library();
        this.trials = new Tower[] {
            new Exam(),         // Floor 1 Trial
            new Maze(),         // Floor 2 Trial
            new CoinFlip(),     // Floor 3 Trial
            new GameLoreQuiz()  // Floor 4 Final Trial + Silver Mirror
        };
        this.scanner = new Scanner(System.in);
    }

    /**
     * Runs the main playable Tricky Tower loop using polymorphic dispatch.
     */
    public void start() {
        System.out.println("==========================================================");
        System.out.println("                 WELCOME TO TRICKY TOWER                  ");
        System.out.println("==========================================================");
        System.out.println("You awaken on Floor 1 with no memory of how you arrived.");
        System.out.println("Your fingernails look strangely dark and hooked in the torchlight.../n");

        boolean running = true;
        while (running && !player.hasEscapedTower()) {
            if (player.isGuardianSummoned()) {
                handleGuardianAttack();
                continue;
            }

            int floor = player.getCurrentFloor();
            Tower activeTrial = trials[floor - 1];

            System.out.println("/n----------------------------------------------------------");
            System.out.printf("FLOOR %d / 4 | %s%n", floor, activeTrial.getRoomName());
            System.out.printf("Self: %s | Trial Cleared: %s | Coin Odds: %.0f%%%n",
                    player.getFormTitle(),
                    player.isFloorCleared(floor) ? "YES" : "NO",
                    player.getCoinFlipWinChance() * 100);
            System.out.println("----------------------------------------------------------/n");

            displayFloorOptions(floor + "/n");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("You step away from Tricky Tower for now. Thanks for playing!");
                running = false;
                continue;
            }

            handleChoice(floor, activeTrial, choice);

            // If a failed Coin Flip reset the player back to Floor 1, reset all rooms too
            if (player.getCurrentFloor() == 1 && !player.isFloor1ExamCleared() && floor > 1) {
                resetAllRooms();
            }
        }
        scanner.close();
    }

    /**
     * Displays available actions for the player's current floor.
     */
    private void displayFloorOptions(int floor) {
        System.out.println("1 = Enter this floor's trial (" + trials[floor - 1].getRoomName() + ")");
        if (floor == 1) {
            System.out.println("2 = Visit the Grand Library (Books & Lore)");
        } else if (floor == 4) {
            System.out.println("2 = Look into the Tall Silver Mirror");
        } else {
            System.out.println("2 = Move Down to Floor " + (floor - 1));
        }

        if (floor < 4) {
            System.out.println("3 = Move Up to Floor " + (floor + 1));
        } else {
            System.out.println("3 = Leave the Tricky Tower (Final Exit)");
        }

        System.out.println("4 = Invoke Law V (Destroy Trial)");
        System.out.println("5 = Inspect Tower Laws");
        if (floor == 4) {
            System.out.println("6 = Move Down to Floor 3");
        } else if (floor == 1) {
            System.out.println("6 = Try to Leave Tower Early");
        }
        System.out.println("0 = Quit Game");
    }

    /**
     * Dispatches the player's menu selection to the appropriate polymorphic room or trial.
     */
    private void handleChoice(int floor, Tower activeTrial, String choice) {
        switch (choice) {
            case "1":
                // Polymorphic call via Playable / Tower
                activeTrial.play(player, scanner);
                break;

            case "2":
                if (floor == 1) {
                    library.play(player, scanner);
                } else if (floor == 4) {
                    ((GameLoreQuiz) activeTrial).inspectMirror(player);
                } else {
                    System.out.println(player.moveDown());
                }
                break;

            case "3":
                if (floor == 1 && !player.getInventory().isEmpty()) {
                    System.out.println("Law III Violated! You tried to carry " + player.getInventory()
                            + " up the stairs without returning it to the Library!");
                    library.enforceRule(player, "takeBookOutside");
                } else if (floor < 4) {
                    System.out.println(player.moveUp());
                } else {
                    ((GameLoreQuiz) activeTrial).attemptExit(player);
                }
                break;

            case "4":
                // Polymorphic Law V template method dispatch
                activeTrial.destroyTrial(player);
                break;

            case "5":
                printTowerLaws();
                break;

            case "6":
                if (floor == 4) {
                    System.out.println(player.moveDown());
                } else if (floor == 1) {
                    activeTrial.enforceRule(player, "leaveTowerEarly");
                } else {
                    System.out.println("Invalid choice.");
                }
                break;

            default:
                System.out.println("Invalid choice. Please enter a valid menu option.");
        }
    }

    /**
     * Handles an active Guardian encounter triggered by breaking a Tower law.
     */
    private void handleGuardianAttack() {
        System.out.println("\n!!! THE TOWER GUARDIAN IS HUNTING YOU !!!");
        if (player.hasLearnedRule5() && player.hasTalkedToGambler()) {
            System.out.print("You know Law V and the Gambler's secret latch! Type 'escape' to evade: ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("escape") || input.equals("escape guardian")) {
                player.setGuardianSummoned(false);
                System.out.println("You slip through the hidden latch until the Guardian's footsteps fade!");
                return;
            }
        }
        System.out.println("The Tower Guardian strikes you down and resets your progress to Floor 1...");
        player.resetProgress();
        resetAllRooms();
    }

    /**
     * Prints the laws of Tricky Tower, revealing Law V once learned from the Lore Book.
     */
    private void printTowerLaws() {
        System.out.println("\n=== THE LAWS OF TRICKY TOWER ===");
        System.out.println("1. It is forbidden to leave the tower before completing the trials.");
        System.out.println("2. It is forbidden to violate the rules of the trials.");
        System.out.println("3. It is forbidden to disrespect the library.");
        System.out.println("4. It is forbidden to destroy the tower.");
        if (player.hasLearnedRule5()) {
            System.out.println("5. It is NOT forbidden to destroy the trials.");
        } else {
            System.out.println("5. [Effaced — read the Lore Book in the Library...]");
        }
    }

    /**
     * Polymorphically resets the Library and every trial through the {@link Playable} interface.
     */
    private void resetAllRooms() {
        Playable[] allRooms = new Playable[] {
            library, trials[0], trials[1], trials[2], trials[3]
        };
        for (Playable room : allRooms) {
            room.reset();
        }
    }

    /**
     * Main entry point to run Tricky Tower.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        TrickyTower game = new TrickyTower();
        game.start();
    }
}
