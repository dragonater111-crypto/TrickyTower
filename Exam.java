import java.util.Scanner;

/**
 * Floor 1 Trial: The Calculus Examination.
 * Extends {@link Tower} to participate polymorphically in the Tricky Tower game loop
 * while preserving the static {@link #runExam()} and {@link #hasPassed(int, int)} methods.
 */
public class Exam extends Tower {

    private static final double PASSING_PERCENT = 80.0;

    private static final String[] QUESTIONS = {
        "1. What is the derivative of x^2?",
        "2. What is the derivative of sin(x)?",
        "3. What is the integral of 2x dx? (omit +C)",
        "4. What is the limit of sin(x)/x as x approaches 0?",
        "5. What is the derivative of e^x?",
        "6. What is the derivative of ln(x)?",
        "7. What is the integral of cos(x) dx? (omit +C)",
        "8. What is the derivative of x^3?",
        "9. What is the integral of x dx from 0 to 1?",
        "10. What is the derivative of 5x?"
    };

    // Each question can have several accepted answers
    private static final String[][] ANSWERS = {
        { "2x" },
        { "cos(x)", "cosx" },
        { "x^2" },
        { "1" },
        { "e^x", "exp(x)" },
        { "1/x", "x^-1" },
        { "sin(x)", "sinx" },
        { "3x^2" },
        { "1/2", "0.5", ".5" },
        { "5" }
    };

    /**
     * Constructs the Floor 1 Calculus Exam trial.
     */
    public Exam() {
        super(1, "The Calculus Examination (Floor 1 Trial)");
    }

    // Strips spaces, asterisks, and case so "2 * x" matches "2x"
    private static String normalize(String s) {
        return s.toLowerCase().replaceAll("[\\s*]", "");
    }

    private static boolean isCorrect(String response, String[] accepted) {
        String cleaned = normalize(response);
        for (String answer : accepted) {
            if (cleaned.equals(normalize(answer))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks whether the given score meets the passing percentage.
     *
     * @param correct number of correct answers
     * @param total   total number of questions
     * @return true if passed, false otherwise
     */
    public static boolean hasPassed(int correct, int total) {
        return (correct * 100.0 / total) >= PASSING_PERCENT;
    }

    /**
     * Runs the 10-question Calculus exam using a shared Scanner.
     *
     * @param scanner shared input scanner
     * @return true if passed, false otherwise
     */
    public static boolean runExam(Scanner scanner) {
        int correct = 0;

        for (int i = 0; i < QUESTIONS.length; i++) {
            System.out.println(QUESTIONS[i]);
            System.out.print("> ");
            String response = scanner.nextLine();
            if (isCorrect(response, ANSWERS[i])) {
                correct++;
            }
        }

        System.out.printf("%nScore: %d/%d (%.1f%%)%n",
                correct, QUESTIONS.length, correct * 100.0 / QUESTIONS.length);

        return hasPassed(correct, QUESTIONS.length);
    }

    /**
     * Standalone exam entry helper preserved for compatibility.
     *
     * @return true if passed, false otherwise
     */
    public static boolean runExam() {
        return runExam(new Scanner(System.in));
    }

    @Override
    protected void onTrialDestroyed(Player player) {
        player.setFloor1ExamCleared(true);
        System.out.println("Invoking Law V, you shatter the chalk Calculus Slate without touching a single Library book!");
        System.out.println("The staircase to Floor 2 is now unlocked.");
    }

    @Override
    public boolean play(Player player, Scanner scanner) {
        if (player.isFloor1ExamCleared()) {
            System.out.println("You have already cleared the Calculus Exam. Climb the stairs to Floor 2!");
            return true;
        }

        System.out.println("\n=== " + roomName + " ===");
        System.out.println("As you grip the chalk, your fingernails look oddly dark and hooked like talons.");
        System.out.println("Answer all 10 questions correctly (100%) to unlock Floor 2.");
        System.out.println();

        boolean passed = runExam(scanner);
        if (passed) {
            player.setFloor1ExamCleared(true);
            System.out.println("You have passed the exam! The staircase to Floor 2 is now unlocked.");
        } else {
            System.out.println("You failed the EXAM. Study the Calculus Textbook (or uncover Law V) and try again!");
        }
        return passed;
    }

    public static void main(String[] args) {
        boolean passed = runExam();
        String passedString = passed
                ? "You have passed the exam"
                : "You failed the EXAM you can try again later";
        System.out.println(passedString);
    }
}
