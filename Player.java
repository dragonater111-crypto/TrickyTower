import java.util.ArrayList;
import java.util.List;

/**
 * Represents the player's state, progression flags, inventory, and transformation
 * stage in Tricky Tower. Game loop and floor-specific mechanics are delegated
 * to {@link Tower} subclasses and {@link TrickyTower}.
 */
public class Player {
    private String name;
    private int currentFloor;

    // Trial progression flags across all four floors
    private boolean floor1ExamCleared;
    private boolean floor2MazeCleared;
    private boolean floor3TrialCleared;
    private boolean floor4TrialCleared;
    private boolean floor5CoinFlipCleared;

    // Coin flip modifier flags
    private boolean talkedToGambler;
    private boolean trainedCoinFlip;
    private boolean readCoinFlipBook;

    // Tower rule, Guardian, and Goblin transformation flags
    private boolean learnedRule5;
    private boolean guardianSummoned;
    private boolean lookedInMirror;
    private boolean escapedTower;
    private int goblinStage; // 0 = Unaware, 1 = Maze Reflections, 2 = Gambler Remarks, 3 = Mirror Truth

    // Books currently held by the player
    private List<String> inventory;

    /**
     * Constructs a new Player starting on Floor 1.
     *
     * @param name the player's starting title or name
     */
    public Player(String name) {
        this.name = name;
        this.inventory = new ArrayList<>();
        resetProgress();
    }

    /**
     * Resets all player progress, flags, and inventory back to Floor 1.
     */
    public void resetProgress() {
        this.currentFloor = 1;
        this.floor1ExamCleared = false;
        this.floor2MazeCleared = false;
        this.floor3TrialCleared = false;
        this.floor4TrialCleared = false;
        this.floor5CoinFlipCleared = false;
        this.talkedToGambler = false;
        this.trainedCoinFlip = false;
        this.readCoinFlipBook = false;
        this.learnedRule5 = false;
        this.guardianSummoned = false;
        this.lookedInMirror = false;
        this.escapedTower = false;
        this.goblinStage = 0;
        this.inventory.clear();
    }

    /**
     * Calculates the player's probability of winning a coin flip (0.50 to 0.90).
     *
     * @return the current win probability between 0.50 and 0.95
     */
    public double getCoinFlipWinChance() {
        double odds = 0.50; // Base 50% coin flip
        if (talkedToGambler) {
            odds += 0.15;   // +15% for talking to the Gambler NPC
        }
        if (trainedCoinFlip) {
            odds += 0.15;   // +15% for practicing at the training table
        }
        if (readCoinFlipBook) {
            odds += 0.10;   // +10% for reading Book3 in the Library
        }
        return Math.min(odds, 0.95);
    }

    /**
     * Checks if the trial on the specified floor is completed.
     *
     * @param floor the floor number (1-4)
     * @return true if the floor's trial has been cleared, false otherwise
     */
    public boolean isFloorCleared(int floor) {
        switch (floor) {
            case 1: return floor1ExamCleared;
            case 2: return floor2MazeCleared;
            case 3: return floor3TrialCleared || floor5CoinFlipCleared;
            case 4: return floor4TrialCleared;
            case 5: return floor5CoinFlipCleared;
            default: return false;
        }
    }

    /**
     * Checks if all four floor trials are complete so the player can leave the tower.
     *
     * @return true if all four trials are cleared, false otherwise
     */
    public boolean hasCompletedAllTrials() {
        return floor1ExamCleared
                && floor2MazeCleared
                && (floor3TrialCleared || floor5CoinFlipCleared)
                && floor4TrialCleared;
    }

    /**
     * Moves the player up one floor if the current floor's trial is complete.
     *
     * @return a message describing the movement result
     */
    public String moveUp() {
        if (currentFloor >= 4) {
            return "You are already on Floor 4, the top floor of the tower.";
        }
        if (!isFloorCleared(currentFloor)) {
            return "The staircase to Floor " + (currentFloor + 1)
                    + " is locked until you complete Floor " + currentFloor + "'s trial.";
        }
        currentFloor++;
        return "You ascend the stone staircase to Floor " + currentFloor + ".";
    }

    /**
     * Moves the player down one floor.
     *
     * @return a message describing the descent
     */
    public String moveDown() {
        if (currentFloor <= 1) {
            return "You are already on Floor 1 (The Library & Calculus Exam).";
        }
        currentFloor--;
        return "You descend the staircase to Floor " + currentFloor + ".";
    }

    // --- Getters and Setters ---

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public boolean isFloor1ExamCleared() {
        return floor1ExamCleared;
    }

    public void setFloor1ExamCleared(boolean floor1ExamCleared) {
        this.floor1ExamCleared = floor1ExamCleared;
    }

    public boolean isFloor2MazeCleared() {
        return floor2MazeCleared;
    }

    public void setFloor2MazeCleared(boolean floor2MazeCleared) {
        this.floor2MazeCleared = floor2MazeCleared;
    }

    public boolean isFloor3TrialCleared() {
        return floor3TrialCleared;
    }

    public void setFloor3TrialCleared(boolean floor3TrialCleared) {
        this.floor3TrialCleared = floor3TrialCleared;
    }

    public boolean isFloor4TrialCleared() {
        return floor4TrialCleared;
    }

    public void setFloor4TrialCleared(boolean floor4TrialCleared) {
        this.floor4TrialCleared = floor4TrialCleared;
    }

    public boolean isFloor5CoinFlipCleared() {
        return floor5CoinFlipCleared;
    }

    public void setFloor5CoinFlipCleared(boolean floor5CoinFlipCleared) {
        this.floor5CoinFlipCleared = floor5CoinFlipCleared;
        if (floor5CoinFlipCleared) {
            this.floor3TrialCleared = true;
        }
    }

    public boolean hasTalkedToGambler() {
        return talkedToGambler;
    }

    public void setTalkedToGambler(boolean talkedToGambler) {
        this.talkedToGambler = talkedToGambler;
    }

    public boolean hasTrainedCoinFlip() {
        return trainedCoinFlip;
    }

    public void setTrainedCoinFlip(boolean trainedCoinFlip) {
        this.trainedCoinFlip = trainedCoinFlip;
    }

    public boolean hasReadCoinFlipBook() {
        return readCoinFlipBook;
    }

    public void setReadCoinFlipBook(boolean readCoinFlipBook) {
        this.readCoinFlipBook = readCoinFlipBook;
    }

    public boolean hasLearnedRule5() {
        return learnedRule5;
    }

    public void setLearnedRule5(boolean learnedRule5) {
        this.learnedRule5 = learnedRule5;
    }

    public boolean isGuardianSummoned() {
        return guardianSummoned;
    }

    public void setGuardianSummoned(boolean guardianSummoned) {
        this.guardianSummoned = guardianSummoned;
    }

    public boolean hasLookedInMirror() {
        return lookedInMirror;
    }

    public void setLookedInMirror(boolean lookedInMirror) {
        this.lookedInMirror = lookedInMirror;
    }

    public boolean hasEscapedTower() {
        return escapedTower;
    }

    public void setEscapedTower(boolean escapedTower) {
        this.escapedTower = escapedTower;
    }

    public int getGoblinStage() {
        return goblinStage;
    }

    public void setGoblinStage(int goblinStage) {
        this.goblinStage = Math.max(this.goblinStage, goblinStage);
    }

    /**
     * Returns a narrative label reflecting the player's current awareness of their Goblin curse.
     *
     * @return current form label
     */
    public String getFormTitle() {
        switch (goblinStage) {
            case 0: return "Unremembered Wanderer";
            case 1: return "Distorted Silhouette";
            case 2: return "Green-Skinned Outcast";
            default: return "Goblin of the Tower";
        }
    }

    public List<String> getInventory() {
        return inventory;
    }

    /**
     * Convenience entry point that launches the game via {@link TrickyTower}.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        TrickyTower.main(args);
    }
}