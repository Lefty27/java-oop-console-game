package enums;

/**
 * Represents the target type for spell cards.
 * Defines which types of troops a spell can affect.
 */
public enum SpellTargetType {
    GROUND_ONLY,  // Can only affect ground troops (MELEE, BUILDING)
    AIR_ONLY,     // Can only affect air troops (FLYING, RANGED)
    BOTH;         // Can affect all troop types

    /**
     * Returns a human-readable description of the target type.
     * @return Description string
     */
    public String getDescription() {
        switch (this) {
            case GROUND_ONLY:
                return "Ground troops only";
            case AIR_ONLY:
                return "Air troops only";
            case BOTH:
                return "All troops";
            default:
                return "Unknown";
        }
    }

    /**
     * Returns an emoji indicator for the target type.
     * @return Emoji string
     */
    public String getEmoji() {
        switch (this) {
            case GROUND_ONLY:
                return "🌍";
            case AIR_ONLY:
                return "☁️";
            case BOTH:
                return "🌐";
            default:
                return "❓";
        }
    }
}
