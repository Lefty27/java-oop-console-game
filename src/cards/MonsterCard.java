package cards;

import org.w3c.dom.ls.LSOutput;
import player.Player;
import game.Game;

/**
 * Represents a monster card to fight against.
 */

public class MonsterCard extends Card{
    private int level;
    private int goldReward;
    private int levelReward;
    private String penaltyDescription;

    public MonsterCard(String name, int level, int goldReward, String penaltyDescription){
        super (name, "A monster of level " + level);
        this.level = level;
        this.goldReward = goldReward;
        this.levelReward = 1;
        this.penaltyDescription = penaltyDescription;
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

    public String getPenaltyDescription() {
        return penaltyDescription;
    }

    @Override
    public void applyEffect(Player player, Game game) {
        System.out.println("\n===== A wild monster appears! =====");
        System.out.println(player.getName() + " is facing monster: " + getName() + " (Level " + level + ")");

        int playerPower = player.calcTotalPower();
        System.out.println(player.getName() + "'s total power: " + playerPower);
        System.out.println(getName() + "'s level: " + level);

        if (playerPower >= level) {
            System.out.println(player.getName() + " defeated the monster " + getName() + "!\uD83C\uDFC6" );
            player.addLevel(levelReward);
            player.addGold(goldReward);
        } else {
            System.out.println("" + player.getName() + " was defeated by the monster " + getName() + ".\uD83D\uDC80");
            System.out.println("Penalty: " + penaltyDescription);
            applyPenalty(player);
        }

        System.out.println("=====================================\n");
    }

    private void applyPenalty(Player player) {
        if (penaltyDescription.contains("level")) {
            int levels = extractNumber(penaltyDescription);
            player.loseLevel(levels);
        } else if (penaltyDescription.contains("HP")) {
            int damage = extractNumber(penaltyDescription);
            player.takeDamage(damage);
        } else if (penaltyDescription.contains("troops")) {
            if (!player.getTroops().isEmpty()) {
                player.removeTroop(player.getTroops().get(0));
            }
        }
    }

    private int extractNumber(String text) {
        String[] parts = text.split(" ");
        for (String part : parts) {
            if (part.matches("-?\\d+")) {
                return Math.abs(Integer.parseInt(part));
            }
        }
        return 1;
    }

    @Override
    public String getCardType() {
        return "Monster 👹";
    }

    @Override
    public String getInfo() {
        return String.format("[%s] %s - Level: %d, Reward: %d \uD83D\uDCB0, Penalty: %s",
                getCardType(),
                getName(),
                level,
                goldReward,
                penaltyDescription);
    }

    @Override
    public String toString() {
        return getName() + " (Level: " + level + ")";
    }
}
