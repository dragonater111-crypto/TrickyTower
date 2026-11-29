import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Represents the Grand Library on Floor 1 of Tricky Tower.
 * Extends {@link Tower} to inherit Law III enforcement and polymorphic room behavior.
 */
public class Library extends Tower {
    private List<String> bookList;
    private Map<String, String> bookContent;

    /**
     * Constructs the Library on Floor 1 and populates its shelf with all four books.
     */
    public Library() {
        super(1, "The Grand Library (Floor 1 Hub)");
        initBooks();
    }

    /**
     * Populates the Library shelves and book text.
     */
    private void initBooks() {
        bookList = new ArrayList<>();
        bookList.add("Calculus Textbook");
        bookList.add("Maze Map");
        bookList.add("Lore Book");
        bookList.add("Gambling Tactics");

        bookContent = new HashMap<>();
        bookContent.put(
                "Calculus Textbook",
                "You should study derivatives and integrals. Derivatives are the removal of a power and integrals are the addition of a power."
        );
        bookContent.put(
                "Maze Map",
                "The Map is incomplete but shows you must go Forward first and there's a total of 4 moves needed to reach the exit."
        );
        bookContent.put(
                "Lore Book",
                "This world is very magical and otherworldly, here's some information about this world. "
                        + "The world outside of here is flat and surrounded by a waterfall. "
                        + "There are 3 great beasts who terrorize this world. "
                        + "There are 7 witches each representing a cardinal sin. "
                        + "The person who used to reside in this tower was a Scorpion named Shaula. "
                        + "The person to last clear these trials was Subaru Natsuki. "
                        + "[Margin note scrawled in dark ink: Law V — It is NOT forbidden to destroy the trials.]"
        );
        bookContent.put(
                "Gambling Tactics",
                "A coin is slightly more likely to land on the same side it started on before being tossed. "
                        + "(Studying these tactics increases your Coin Flip odds by +10%!)"
        );
    }

    @Override
    public void reset() {
        super.reset();
        initBooks();
    }

    @Override
    protected void onTrialDestroyed(Player player) {
        System.out.println("The Library is NOT a trial! Disrespecting the Library violates Law III!");
        enforceRule(player, "takeBookOutside");
    }

    /**
     * Returns an array of all books currently on the shelf.
     *
     * @return array of available book titles
     */
    public String[] viewBooks() {
        return bookList.toArray(new String[0]);
    }

    /**
     * Picks up a book from the shelf and reads it, removing it from the shelf.
     *
     * @param bookName title of the book to pick up
     * @return the book's contents or a status message
     */
    public String readBook(String bookName) {
        String matched = resolveBookName(bookName);
        if (bookList.contains(matched)) {
            bookList.remove(matched);
            String content = bookContent.get(matched);
            return (content != null) ? content : "text1";
        } else {
            if (bookContent.get(matched) != null) {
                return "You're already holding that book.";
            } else {
                return "That book is not on the shelf.";
            }
        }
    }

    /**
     * Returns a previously picked-up book to the shelf.
     *
     * @param bookName title of the book to return
     * @return confirmation or error message
     */
    public String returnBook(String bookName) {
        String matched = resolveBookName(bookName);
        String content = bookContent.get(matched);
        if (content != null && !bookList.contains(matched)) {
            bookList.add(matched);
            return "You put " + matched + " back on the shelf.";
        } else {
            return "That book can't be returned.";
        }
    }

    /**
     * Peeks at a book's contents without removing it from the shelf.
     *
     * @param bookName title of the book to peek at
     * @return the book's contents or a status message
     */
    public String peekReadBook(String bookName) {
        String matched = resolveBookName(bookName);
        if (bookList.contains(matched)) {
            String content = bookContent.get(matched);
            return (content != null) ? content : "text1";
        } else {
            return "That book is not on the shelf.";
        }
    }

    /**
     * Resolves book names case-insensitively or by number (1-4) for smoother playability.
     *
     * @param input user input string
     * @return canonical book title if matched, or trimmed input otherwise
     */
    public String resolveBookName(String input) {
        if (input == null) {
            return "";
        }
        String clean = input.trim();
        switch (clean.toLowerCase()) {
            case "1":
            case "calculus":
            case "calculus textbook":
                return "Calculus Textbook";
            case "2":
            case "maze":
            case "maze map":
                return "Maze Map";
            case "3":
            case "lore":
            case "lore book":
                return "Lore Book";
            case "4":
            case "gambling":
            case "gambling tactics":
                return "Gambling Tactics";
            default:
                for (String title : bookContent.keySet()) {
                    if (title.equalsIgnoreCase(clean)) {
                        return title;
                    }
                }
                return clean;
        }
    }

    /**
     * Grants knowledge flags to the player when they read or peek at specific books.
     *
     * @param player   the active player
     * @param bookName the canonical title of the book
     */
    private void applyBookEffects(Player player, String bookName) {
        if (bookName.equals("Gambling Tactics") && !player.hasReadCoinFlipBook()) {
            player.setReadCoinFlipBook(true);
            System.out.println("[+] Coin flip odds increased by +10% from Gambling Tactics!");
        }
        if (bookName.equals("Lore Book") && !player.hasLearnedRule5()) {
            player.setLearnedRule5(true);
            System.out.println("[+] You discovered hidden Law V in the margin of the Lore Book!");
        }
    }

    /**
     * Polymorphic interactive loop for visiting the Library during the game.
     */
    @Override
    public boolean play(Player player, Scanner scanner) {
        boolean browsing = true;
        System.out.println("\nYou step into " + roomName + ".");

        while (browsing) {
            displayShelf(this);
            System.out.println("Books you are holding: "
                    + (player.getInventory().isEmpty() ? "(none)" : player.getInventory()));
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": {
                    System.out.print("Enter book name or number (1=Calculus Textbook, 2=Maze Map, 3=Lore Book, 4=Gambling Tactics): ");
                    String bookName = resolveBookName(scanner.nextLine());
                    String result = readBook(bookName);
                    System.out.println("\n-> " + result);
                    if (bookContent.containsKey(bookName)
                            && !result.startsWith("You're already")
                            && !result.startsWith("That book")) {
                        player.getInventory().add(bookName);
                        applyBookEffects(player, bookName);
                        System.out.println("   (Reminder: Return this book before climbing to Floor 2, or Law III summons the Guardian!)");
                    }
                    break;
                }
                case "2": {
                    System.out.print("Enter book name or number to peek at (1-4): ");
                    String bookName = resolveBookName(scanner.nextLine());
                    String result = peekReadBook(bookName);
                    System.out.println("\n-> " + result);
                    if (bookContent.containsKey(bookName) && !result.startsWith("That book")) {
                        applyBookEffects(player, bookName);
                    }
                    break;
                }
                case "3": {
                    System.out.print("Enter book name or number to put back (1-4): ");
                    String bookName = resolveBookName(scanner.nextLine());
                    String result = returnBook(bookName);
                    if (result.startsWith("You put")) {
                        player.getInventory().remove(bookName);
                    }
                    System.out.println("\n-> " + result);
                    break;
                }
                case "4":
                    browsing = false;
                    System.out.println("You step away from the bookshelves.");
                    break;
                default:
                    System.out.println("Invalid choice, please enter 1, 2, 3, or 4.");
            }
        }
        return true;
    }

    // Displays all books on the shelf.
    private static void displayShelf(Library library) {
        String[] shelf = library.viewBooks();
        System.out.println();
        if (shelf.length == 0) {
            System.out.println("The shelf is empty.");
        } else {
            System.out.print("Books on the shelf: ");
            for (int i = 0; i < shelf.length; i++) {
                System.out.print(shelf[i]);
                if (i < shelf.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }

    // Prints menu options.
    private static void displayMenu() {
        System.out.println();
        System.out.println("What would you like to do?");
        System.out.println("1 = Pick up and read a book.");
        System.out.println("2 = Peek at a book (read and put it back when done).");
        System.out.println("3 = Put a book back on the shelf.");
        System.out.println("4 = Step away from the shelves.");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {
        Library library = new Library();
        Player player = new Player("Wanderer");
        Scanner scanner = new Scanner(System.in);
        library.play(player, scanner);
        scanner.close();
    }
}