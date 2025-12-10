package enums;

public enum TroopType {
    MELEE,
    RANGED,
    FLYING,
    BUILDING;

    public String getDescription(){
        switch(this) {
            case MELEE:
                return "Close range";
            case RANGED:
                return "Long range";
            case FLYING:
                return "Flying";
            case BUILDING:
                return "Building";
            default:
                return "Unknown";
        }
    }

    public String getEmoji(){
        switch (this) {
            case MELEE:
                return "⚔️";
            case RANGED:
                return "🏹";
            case FLYING:
                return "🕊️";
            case BUILDING:
                return "🏰";
            default:
                return "❓";
        }
    }

    public boolean canAttackFlying(){
        return this == RANGED || this == BUILDING;
    }
}
