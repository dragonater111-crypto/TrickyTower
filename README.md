Getting Started with Tricky Tower

Welcome to Tricky Tower, a four-floor console adventure built in Java using object-oriented design. Follow the steps below to download, compile, and run the game on your computer.

Prerequisites

You need the Java Development Kit (JDK) (version 11 or newer) installed on your machine.

To check if Java is already installed, open a terminal (Command Prompt, PowerShell, or macOS/Linux Terminal) and run:

java -version
javac -version


If either command is not recognized, download and install the latest LTS JDK from Adoptium (Eclipse Temurin) or Oracle JDK, then restart your terminal.

Step 1: Download the Project

Choose either method below to get the files onto your computer:

Option A: Download as a ZIP (No Git Required)

Go to the Tricky Tower GitHub repository page.

Click the green <> Code button and select Download ZIP (or download the .zip from the Releases tab).

Extract (unzip) the downloaded folder to a convenient location, such as your Desktop or Documents folder.

Option B: Clone with Git

Open your terminal and run:

git clone <your-repository-url>
cd TrickyTower


Step 2: Verify the Project Files

Make sure all 9 Java source files are located together in the same folder:

Playable.java — Interface defining playable room behavior

Tower.java — Abstract superclass for Tower laws, Guardian enforcement, and Law V

Player.java — Tracks player floor, trial progress, coin odds, and inventory

Library.java — Floor 1 Grand Library (books, hints, and lore)

Exam.java — Floor 1 Calculus Examination trial

Maze.java — Floor 2 Shifting Labyrinth trial

CoinFlip.java — Floor 3 Gambler's Den & Iron Coin Flip trial

GameLoreQuiz.java — Floor 4 Game Lore Quiz & Silver Mirror ending

TrickyTower.java — Main entry point and polymorphic game controller

Step 3: Compile and Run the Game

Option A: Using the Terminal (Windows, macOS, or Linux)

Open a terminal and navigate into the folder containing the .java files:

cd path/to/TrickyTower


Compile all 9 Java files:

javac Playable.java Tower.java Player.java Library.java Exam.java Maze.java CoinFlip.java GameLoreQuiz.java TrickyTower.java


Launch the game:

java TrickyTower


Option B: Using VS Code

Open VS Code with the Extension Pack for Java installed.

Go to File → Open Folder... and select your TrickyTower folder.

Open TrickyTower.java in the editor.

Click the Run ▶ button in the top-right corner (or press F5).

Play directly inside the integrated Terminal panel at the bottom of VS Code.

Quick Gameplay Guide

Menu Controls: Type the number next to your chosen action and press Enter. Enter 0 on any floor menu to quit.

Floor 1 — Library & Calculus Exam: Browse the four books in the Library (Calculus Textbook, Maze Map, Lore Book, Gambling Tactics) to gather clues and boost your odds. Always return any picked-up books before climbing the stairs, or you will break Law III and summon the Tower Guardian.

Floor 2 — Shifting Labyrinth: Navigate the sequence of moves (Forward, Left, Right) to reach the exit.

Floor 3 — Gambler's Den & Coin Flip: Talk to the Gambler and practice at the table to improve your win odds before flipping the iron coin. Losing the flip resets your progress back to Floor 1.

Floor 4 — Game Lore Quiz & Silver Mirror: Answer all 7 lore questions from the Library's Lore Book, look into the Tall Silver Mirror, and step through the final exit.

Secret Mechanic: Read the Lore Book carefully to uncover Law V (4 = Invoke Law V (Destroy Trial)).

Troubleshooting

javac is not recognized: Make sure you installed a JDK (not just a JRE) and that Java's bin folder is added to your system PATH.

error: cannot find symbol when compiling: Confirm you are inside the exact folder that holds all 9 .java files and that no old .class files from an earlier version are left behind (delete any old .class files and re-run javac).

Could not find or load main class TrickyTower: Ensure step 2 (javac ...) completed without errors and that you run java TrickyTower from the same directory.