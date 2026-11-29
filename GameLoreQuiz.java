import java.util.Scanner;

/**
 * Floor 4 Final Trial: The Game Lore Quiz and the Tall Silver Mirror.
 * Extends {@link Tower} to participate polymorphically in the Tricky Tower game loop,
 * testing the player's knowledge of the Library's Lore Book before unveiling their
 * true Goblin form at the exit mirror.
 */
public class GameLoreQuiz extends Tower {

    // Lore questions for the quiz
    private final String[] questions = {
        "1. What surrounds the world outside of the tower?",
        "2. How many great beasts terrorize this world?",
        "3. How many witches are there?",
        "4. What does each witch represent?",
        "5. What kind of creature used to live in this tower?",
        "6. What was the name of the one who used to live in this tower?",
        "7. Who was the last person to clear these trials?"
    };

    // Correct answers for the quiz
    private final String[] answers = {
        "waterfall",
        "3",
        "7",
        "cardinal sin",
        "scorpion",
        "shaula",
        "subaru natsuki"
    };

    private int score;

    /**
     * Constructs the Floor 4 Game Lore Quiz trial.
     */
    public GameLoreQuiz() {
        super(4, "The Game Lore Quiz & Silver Mirror (Floor 4 Final Trial)");
        this.score = 0;
    }

    @Override
    public void reset() {
        super.reset();
        this.score = 0;
    }

    @Override
    protected void onTrialDestroyed(Player player) {
        player.setFloor4TrialCleared(true);
        System.out.println("Invoking Law V, you cleave the Archivist's Quiz Lectern in two!");
        inspectMirror(player);
    }

    /**
     * Checks if the player's answer matches the expected answer (ignoring case and extra spaces).
     *
     * @param questionNumber 0-based question index
     * @param playerAnswer   the player's typed answer
     * @return true if correct, false otherwise
     */
    public boolean checkAnswer(int questionNumber, String playerAnswer) {
        String cleanAnswer = playerAnswer.trim().toLowerCase();
        return cleanAnswer.equals(answers[questionNumber]);
    }

    /**
     * Runs the 7-question Game Lore Quiz using a shared Scanner.
     *
     * @param scanner shared input scanner
     * @return true if every question was answered correctly, false otherwise
     */
    public boolean runQuiz(Scanner scanner) {
        score = 0;

        System.out.println("\nWelcome to the Game Lore Quiz!");
        System.out.println("Answer every question correctly to pass.");
        System.out.println();

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            System.out.print("> ");
            String playerAnswer = scanner.nextLine();

            if (checkAnswer(i, playerAnswer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong!");
            }
            System.out.println();
        }

        System.out.println("Score: " + score + "/" + questions.length);
        return hasPassed();
    }

    /**
     * Standalone quiz entry helper preserved for compatibility.
     *
     * @return true if passed, false otherwise
     */
    public boolean runQuiz() {
        return runQuiz(new Scanner(System.in));
    }

    @Override
    public boolean play(Player player, Scanner scanner) {
        if (player.isFloor4TrialCleared()) {
            System.out.println("You have already passed the Game Lore Quiz!");
            inspectMirror(player);
            return true;
        }

        System.out.println("\n=== " + roomName + " ===");
        boolean passed = runQuiz(scanner);

        if (passed) {
            player.setFloor4TrialCleared(true);
            System.out.println("You have passed the Game Lore Quiz! The final lock opens.");
            inspectMirror(player);
        } else {
            System.out.println("You failed the Game Lore Quiz. Descend to Floor 1 to read the Lore Book and try again.");
        }
        return passed;
    }

    /**
     * Triggers the climactic Silver Mirror realization right before exiting the tower.
     *
     * @param player the active player
     */
    public void inspectMirror(Player player) {
        player.setLookedInMirror(true);
        player.setGoblinStage(3);
        player.setName("Goblin");
        System.out.println("\n=== THE TALL SILVER MIRROR ===");
        System.out.println("Right before the exit stands a tall mirror of polished silver.");
        System.out.println("You look into the glass—and freeze. Staring back are jagged, pointed ears,");
        System.out.println("yellow slit-pupiled eyes, crooked fangs, clawed hands, and moss-green skin.");
        System.out.println("The puddle reflections in the maze and the Gambler's remarks were real.");
        System.out.println("By stepping into the Tricky Tower, you have become a GOBLIN.");
    }

    /**
     * Handles attempting to leave the tower from the summit exit.
     *
     * @param player the active player
     */
    public void attemptExit(Player player) {
        if (!player.hasCompletedAllTrials()) {
            enforceRule(player, "leaveTowerEarly");
            return;
        }
        if (!player.hasLookedInMirror()) {
            inspectMirror(player);
        }
        player.setEscapedTower(true);
        System.out.println("\n==========================================================");
        System.out.println("                EPILOGUE: SHUNNED BY THE WORLD            ");
        System.out.println("==========================================================");
        System.out.println("You push open the heavy oak doors and step out of the Tricky Tower.");
        System.out.println("Villagers on the road freeze at the sight of your green skin, claws,");
        System.out.println("and pointed ears: 'A Goblin! A cursed Goblin from the Tower!'");
        System.out.println("Driven away with stones and iron pikes, you realize the tower's");
        System.out.println("cruelest trick: you conquered every trial, yet lost your humanity.");
    }

    // The player only passes if they get every question right
    public boolean hasPassed() {
        return score == questions.length;
    }

    public int getScore() {
        return score;
    }

    public static void main(String[] args) {
        GameLoreQuiz quiz = new GameLoreQuiz();
        boolean passed = quiz.runQuiz();

        if (passed) {
            System.out.println("You have passed the Game Lore Quiz!");
        } else {
            System.out.println("You failed the Game Lore Quiz. Read the Lore Book and try again.");
        }
    }
}