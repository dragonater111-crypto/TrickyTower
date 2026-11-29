import java.util.Random;
import java.util.Scanner;

/**
 * Floor 3 Trial: The Gambler's Den and the Weighted Iron Coin Flip.
 * Extends {@link Tower} to participate polymorphically in the Tricky Tower game loop.
 * Odds of winning increase if the player reads Gambling Tactics, talks to the Gambler NPC,
 * and trains at the practice table.
 */
public class CoinFlip extends Tower {
    private final Random random;
    private Scanner scanner;
    private boolean trialCompleted;

    /**
     * Constructs the Floor 3 Coin Flip trial.
     */
    public CoinFlip() {
        super(3, "The Gambler's Den & Iron Coin Flip (Floor 3 Trial)");
        this.random = new Random();
        this.scanner = new Scanner(System.in);
        this.trialCompleted = false;
    }

    @Override
    public void reset() {
        super.reset();
        this.trialCompleted = false;
    }

    @Override
    protected void onTrialDestroyed(Player player) {
        System.out.println("The Gambler laughs: 'You can't smash a coin toss, little green-skin! Call Heads or Tails.'");
    }

    @Override
    public boolean play(Player player, Scanner sharedScanner) {
        if (player.isFloor3TrialCleared() || player.isFloor5CoinFlipCleared()) {
            System.out.println("You have already beaten the Iron Coin Flip! Ascend to Floor 4.");
            return true;
        }
        this.scanner = sharedScanner;

        boolean inDen = true;
        while (inDen && !player.isFloor3TrialCleared() && player.getCurrentFloor() == 3) {
            System.out.println("\n=== " + roomName + " ===");
            System.out.printf("Current Coin Flip Win Chance: %.0f%%%n", player.getCoinFlipWinChance() * 100);
            System.out.println("1 = Talk to the Gambler NPC");
            System.out.println("2 = Train at the Coin Flip Table");
            System.out.println("3 = Face the Spectral Arbiter (Coin Flip Trial)");
            System.out.println("4 = Step back to Floor 3 menu");
            System.out.print("Enter choice (1-4): ");
            String choice = sharedScanner.nextLine().trim();

            switch (choice) {
                case "1":
                    player.setGoblinStage(2);
                    System.out.println("\nThe Gambler flinches as you step into the lantern light:");
                    System.out.println("'Whoa! You look weird—moss-green skin, pointed ears, yellow eyes...");
                    System.out.println(" Have you not looked in a mirror since stepping into this tower?'");
                    System.out.println(talkToGambler(player));
                    break;
                case "2":
                    player.setGoblinStage(2);
                    System.out.println("\nYour clawed, green fingers snatch the iron coin with eerie goblin speed!");
                    System.out.println(trainCoinFlip(player));
                    break;
                case "3":
                    boolean won = startTrial(player);
                    if (won) {
                        player.setFloor3TrialCleared(true);
                        System.out.println("The staircase to Floor 4 is now unlocked!");
                    }
                    inDen = false;
                    break;
                case "4":
                    inDen = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-4.");
            }
        }
        return player.isFloor3TrialCleared();
    }

    /**
     * Triggered when the player talks to the Gambler NPC.
     *
     * @param player the active player
     * @return dialogue text
     */
    public String talkToGambler(Player player) {
        if (player.hasTalkedToGambler()) {
            return "The Gambler nods quietly. 'Remember: watch the thumb, not the coin.'";
        }
        player.setTalkedToGambler(true);
        return "You speak with the Gambler. He shows you how the tower's coins are weighted. "
                + "(Coin flip odds increased by +15%!)";
    }

    /**
     * Triggered when the player practices coin flipping at the training table.
     *
     * @param player the active player
     * @return training feedback text
     */
    public String trainCoinFlip(Player player) {
        if (player.hasTrainedCoinFlip()) {
            return "You have already honed your reflexes at the training table.";
        }
        player.setTrainedCoinFlip(true);
        return "You spend time practicing the toss and catching the glint of the coin in the dark. "
                + "(Coin flip odds increased by +15%!)";
    }

    /**
     * Starts the interactive Coin Flip trial for the given player.
     *
     * @param player the active player
     * @return true if the player won the toss, false otherwise
     */
    public boolean startTrial(Player player) {
        this.trialCompleted = false;
        double winChance = player.getCoinFlipWinChance();

        System.out.println("\nA spectral figure holds a heavy iron coin before the staircase to Floor 4.");
        System.out.printf("Current chance of calling the flip correctly: %.0f%%%n", winChance * 100);

        String call = promptForCall();
        while (call == null) {
            System.out.println("Invalid choice. Please enter 1 or 2.");
            call = promptForCall();
        }

        boolean won = evaluateFlip(player, call);
        if (won) {
            this.trialCompleted = true;
            player.setFloor5CoinFlipCleared(true);
            player.setFloor3TrialCleared(true);
            System.out.println("The coin lands on " + call + "! The Coin Flip trial is complete.");
        } else {
            String opposite = call.equals("Heads") ? "Tails" : "Heads";
            System.out.println("The coin lands on " + opposite + ". You lost the toss.");
            System.out.println("The tower resets your progress back to Floor 1...");
            player.resetProgress();
        }
        return won;
    }

    /**
     * Prompts the user to call Heads or Tails.
     */
    private String promptForCall() {
        System.out.println();
        System.out.println("Call the coin flip:");
        System.out.println("1 = Heads");
        System.out.println("2 = Tails");
        System.out.print("Enter choice (1-2): ");

        String input = scanner.nextLine().trim();
        switch (input) {
            case "1": return "Heads";
            case "2": return "Tails";
            default: return null;
        }
    }

    /**
     * Evaluates a single coin flip using the player's current modified odds.
     *
     * @param player     the active player
     * @param playerCall "Heads" or "Tails"
     * @return true if the player wins the flip, false otherwise
     */
    public boolean evaluateFlip(Player player, String playerCall) {
        if (playerCall == null || (!playerCall.equalsIgnoreCase("Heads")
                && !playerCall.equalsIgnoreCase("Tails"))) {
            return false;
        }
        double roll = random.nextDouble(); // 0.0 to 1.0
        return roll < player.getCoinFlipWinChance();
    }

    public boolean isTrialCompleted() {
        return trialCompleted;
    }

    public static void main(String[] args) {
        Player player = new Player("Goblin");
        CoinFlip coinFlip = new CoinFlip();

        System.out.println(coinFlip.talkToGambler(player));
        System.out.println(coinFlip.trainCoinFlip(player));
        System.out.println();

        coinFlip.startTrial(player);
    }
}