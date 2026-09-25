package cards;

import player.Player;
import game.Game;
import game.Battle;
import enums.PenaltyType;
import enums.TroopType;

/**
 * Represents a monster card to fight against.
 * A monster is fought as soon as it is drawn, it never stays in the hand.
 */

public class MonsterCard extends Card{
    private int level;
    private int goldReward;
    private int levelReward;
    private PenaltyType penaltyType;
    private int penaltyAmount;
    private TroopType type;

    public MonsterCard(String name, int level, int goldReward,
                       PenaltyType penaltyType, int penaltyAmount, TroopType type){
        super (name, "A monster of level " + level);
        this.level = level;
        this.goldReward = goldReward;
        this.levelReward = 1;
        this.penaltyType = penaltyType;
        this.penaltyAmount = penaltyAmount;
        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public int getGoldReward() {
        return goldReward;
    }

    public int getLevelReward() {
        return levelReward;
    }

    public PenaltyType getPenaltyType() {
        return penaltyType;
    }

    public int getPenaltyAmount() {
        return penaltyAmount;
    }

    public TroopType getType() {
        return type;
    }

    //the text is built from the enum, not the other way around
    public String getPenaltyDescription() {
        return penaltyType.describe(penaltyAmount);
    }

    @Override
    public boolean triggersOnDraw() {
        return true;
    }

    @Override
    public boolean applyEffect(Player player, Game game) {
        Battle battle = new Battle(player, this, game, game.getScanner());
        battle.startBattle();
        return true;
    }

    @Override
    public String getCardType() {
        return "Monster 👹";
    }

    @Override
    public String getInfo() {
        return String.format("[%s] %s %s - Level: %d, Reward: %d 💰, Penalty: %s",
                getCardType(),
                type.getEmoji(),
                getName(),
                level,
                goldReward,
                getPenaltyDescription());
    }

    @Override
    public String toString() {
        return getName() + " (Level: " + level + ")";
    }
}
