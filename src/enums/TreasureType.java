package enums;

public enum TreasureType {
    GOLD,
    ELIXIR,
    ARTIFACT,
    BOOST;

    public String getDescription() {
        switch (this) {
            case GOLD:
                return "Gold";
            case ELIXIR:
                return "Elixir";
            case ARTIFACT:
                return "Artifact";
            case BOOST:
                return "Boost";
            default:
                return "Unknown";
        }
    }

    public String getEmoji() {
        switch (this) {
            case GOLD:
                return "💰";
            case ELIXIR:
                return "💧";
            case ARTIFACT:
                return "👑";
            case BOOST:
                return "⚡";
            default:
                return "❓";
        }
    }
}
