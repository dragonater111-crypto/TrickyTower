
/**
 * Abstract superclass representing the Tricky Tower and its five immutable laws.
 * Implements {@link Playable} and provides shared rule enforcement, Guardian
 * summoning, and the Law V template method to all subclasses ({@link Library},
 * {@link Exam}, {@link Maze}, {@link CoinFlip}, and {@link GameLoreQuiz}).
 */
public abstract class Tower implements Playable {
    private boolean passRules;
    protected final int floorNumber;
    protected final String roomName;

    /**
     * Default constructor initializing a generic Tower instance.
     */
    public Tower() {
        this(0, "Tricky Tower");
    }

    /**
     * Constructs a Tower room or trial assigned to a specific floor.
     *
     * @param floorNumber the 1-based floor number (1-4)
     * @param roomName    the display title of this chamber
     */
    public Tower(int floorNumber, String roomName) {
        this.passRules = true;
        this.floorNumber = floorNumber;
        this.roomName = roomName;
    }

    /**
     * Checks if the player's action breaks one of the five Tower laws.
     *
     * @param action the rule action key
     * @return true if the action complies with Tower laws, false if a law is broken
     */
    public boolean checkRules(String action) {
        switch (action) {
            case "leaveTowerEarly":
                // 1. It is forbidden to leave the tower before completing the trials.
                passRules = false;
                break;
            case "breakTrialRule":
                // 2. It is forbidden to violate the rules of the trials.
                passRules = false;
                break;
            case "takeBookOutside":
                // 3. It is forbidden to disrespect the library.
                passRules = false;
                break;
            case "destroyTower":
                // 4. It is forbidden to destroy the tower.
                passRules = false;
                break;
            case "destroyTrial":
                // 5. It is not forbidden to destroy the trials.
                passRules = true;
                break;
            default:
                passRules = true;
        }
        return passRules;
    }

    /**
     * Summons the Tower Guardian if a rule has been violated.
     *
     * @return true if the Guardian was summoned, false otherwise
     */
    public boolean summonGuardian() {
        if (!passRules) {
            System.out.println("You broke a rule of the tower!");
            System.out.println("The Tower Guardian appears and attacks you!");
            return true;
        }
        return false;
    }

    /**
     * Convenience helper that checks a rule and flags the player if the Guardian appears.
     *
     * @param player the active player
     * @param action the rule action key
     * @return true if the Guardian was summoned, false otherwise
     */
    public boolean enforceRule(Player player, String action) {
        checkRules(action);
        if (summonGuardian()) {
            player.setGuardianSummoned(true);
            return true;
        }
        return false;
    }

    /**
     * Template method for invoking hidden Law V ("It is not forbidden to destroy the trials").
     * Subclasses define how their specific trial reacts via {@link #onTrialDestroyed(Player)}.
     *
     * @param player the active player
     */
    public void destroyTrial(Player player) {
        if (!player.hasLearnedRule5()) {
            System.out.println("You hesitate—read the Lore Book in the Library first to learn Law V!");
            return;
        }
        checkRules("destroyTrial");
        onTrialDestroyed(player);
    }

    /**
     * Polymorphic hook implemented by each subclass to handle Law V trial destruction.
     *
     * @param player the active player
     */
    protected abstract void onTrialDestroyed(Player player);

    @Override
    public void reset() {
        this.passRules = true;
    }

    @Override
    public String getRoomName() {
        return roomName;
    }

    @Override
    public int getFloorNumber() {
        return floorNumber;
    }

    public boolean isPassRules() {
        return passRules;
    }

    public void setPassRules(boolean passRules) {
        this.passRules = passRules;
    }
}