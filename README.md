## Tricky Tower: Getting Started

A console-based, four-floor OOP adventure written in pure Java with no external dependencies.

### Requirements

- **JDK 11+** (`javac` and `java` available on your `PATH`).
- You can download it from here: https://developers.redhat.com/products/openjdk/download

### 1. Get the Source

Clone the repository (or download and extract the `.zip` from **Releases**):

```bash
git clone https://github.com/dragonater111-crypto/TrickyTower.git
cd TrickyTower
```

### 2. Source Files

Verify all **9 `.java` files** are in the project root:

- `Playable.java` — Room and trial interface contract.
- `Tower.java` — Abstract superclass handling Tower laws, Guardian enforcement, and Law V.
- `Player.java` — Player state, floor progression, coin-flip modifiers, and inventory.
- `Library.java` — Floor 1 hub containing shelves, books, and lore flags.
- `Exam.java` — Floor 1 trial (10-question Calculus exam).
- `Maze.java` — Floor 2 trial (directional sequence labyrinth).
- `CoinFlip.java` — Floor 3 trial (Gambler NPC, reflex training, weighted coin flip).
- `GameLoreQuiz.java` — Floor 4 trial (7-question lore quiz, Silver Mirror, and exit epilogue).
- `TrickyTower.java` — Main entry point and polymorphic game loop.

### 3. Build and Run

**CLI (Windows / macOS / Linux):**

```bash
javac *.java
java TrickyTower
```

**IDE (VS Code / IntelliJ):** Open the project folder, open `TrickyTower.java`, and run `main(String[] args)` in the integrated terminal.

### 4. Gameplay Notes

- **Input:** Numeric menu selection (`0` quits from any floor).
- **Floor 1 (Library & Exam):** Inspect the four books (`Calculus Textbook`, `Maze Map`, `Lore Book`, `Gambling Tactics`) for hints and buffs. ***Return any picked-up books before ascending*** to avoid triggering Law III (Guardian).
- **Floor 2 (Labyrinth):** Complete the 4-move sequence (`Forward`, `Left`, `Right`).
- **Floor 3 (Coin Flip):** Talk to the Gambler and train to boost win probability before flipping. *Losing resets progression to Floor 1.*
- **Floor 4 (Lore Quiz & Exit):** Pass all 7 lore questions, inspect the Silver Mirror, and exit.
- **Law V:** Reading `Lore Book` unlocks menu option `4` to destroy eligible trials.

### 5. Troubleshooting

- **`javac` not found:** Confirm a **JDK** (not just a JRE) is installed and its `bin/` directory is in your `PATH`.
- **Symbol or class mismatch errors:** Delete stale `.class` files and recompile:
  ```bash
  rm -f *.class && javac *.java   # macOS / Linux
  del *.class && javac *.java     # Windows
  ```
- **`Could not find or load main class TrickyTower`:** Run `java TrickyTower` from the same directory as the compiled `.class` files.
