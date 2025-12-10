package cards;

import player.Player;
import game.Game;
import enums.CardRarity;

/**
 * Represents a spell card in the card game.
 */
public class SpellCard extends Card {
    private int powerBonus;
    private CardRarity rarity;
    private int elixirCost;

    public SpellCard(String name, String description, int powerBonus, CardRarity rarity, int elixirCost) {
        super(name, description);
        this.powerBonus = powerBonus;
        this.rarity = rarity;
        this.elixirCost = elixirCost;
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

    @Override
    public void applyEffect(Player player, Game game) {
        if (player.spendElixir(elixirCost)) {
            player.addSpell(this);
            System.out.println(player.getName() + " played spell card: " + getName());
        } else {
            System.out.println(player.getName() + " Not enough elixir!");
        }
    }

    @Override
    public String getCardType() {
        return "Spell ✨";
    }

    @Override
    public String getInfo() {
        return String.format("[%s] %s %s - %s, Elixir: %d 💧",
                getCardType(),
                rarity.getSymbol(),
                getName(),
                getDescription(),
                elixirCost);
    }
}
