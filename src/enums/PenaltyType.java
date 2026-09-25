package enums;

/**
 * What happens to a player who loses a battle.
 * Kept as an enum so the battle code does not have to read the penalty text.
 */
public enum PenaltyType {
    LOSE_LEVEL,
    TAKE_DAMAGE,
    LOSE_TROOP;

    public String describe(int amount) {
        switch (this) {
            case LOSE_LEVEL:
                return "Lose " + amount + " level(s)";
            case TAKE_DAMAGE:
                return "Take " + amount + " damage";
            case LOSE_TROOP:
                return "Lose 1 troop";
            default:
                return "Unknown";
        }
    }
}
