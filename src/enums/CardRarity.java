package enums;

public enum CardRarity {
    COMMON(60),
    RARE(25),
    EPIC(12),
    LEGENDARY(3);

    private final int dropChance;

    CardRarity(int dropChance) {
        this.dropChance = dropChance;
    }

    public int getDropChance() {
        return dropChance;
    }

    public String getSymbol() {
        switch (this) {
            case COMMON:
                return "🔵";
            case RARE:
                return "🟠";
            case EPIC:
                return "🟣";
            case LEGENDARY:
                return "🟡";
            default:
                return "❓";
        }
    }

    public String getName(){
        switch(this) {
            case COMMON:
                return "Common";
            case RARE:
                return "Rare";
            case EPIC:
                return "Epic";
            case LEGENDARY:
                return "Legendary";
            default:
                return "Unknown";
        }
    }
}
