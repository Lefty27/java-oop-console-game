package cards;

import player.Player;
import game.Game;
import enums.CardRarity;
import enums.SpellTargetType;

/**
 * Represents a spell card in the card game.
 */
public class SpellCard extends Card {
    private int powerBonus;
    private CardRarity rarity;
    private int elixirCost;
    private SpellTargetType targetType;

    public SpellCard(String name, String description, int powerBonus, CardRarity rarity, int elixirCost, SpellTargetType targetType) {
        super(name, description);
        this.powerBonus = powerBonus;
        this.rarity = rarity;
        this.elixirCost = elixirCost;
        this.targetType = targetType;
    }

    public int getPowerBonus() {
        return powerBonus;
    }

    public CardRarity getRarity() {
        return rarity;
    }

    public int getElixirCost() {
        return elixirCost;
    }

    public SpellTargetType getTargetType() {
        return targetType;
    }

    @Override
    public boolean applyEffect(Player player, Game game) {
        if (!player.spendElixir(elixirCost)) {
            System.out.println(player.getName() + " Not enough elixir!");
            return false;
        }

        //the spell is kept until it is spent in a battle
        player.addSpell(this);
        System.out.println(player.getName() + " played spell card: " + getName());
        return true;
    }

    @Override
    public String getCardType() {
        return "Spell ✨";
    }

    @Override
    public String getInfo() {
        return String.format("[%s] %s %s - %s, Elixir: %d 💧, Target: %s %s",
                getCardType(),
                rarity.getSymbol(),
                getName(),
                getDescription(),
                elixirCost,
                targetType.getEmoji(),
                targetType.getDescription());
    }
}
