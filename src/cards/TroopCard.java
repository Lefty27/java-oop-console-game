package cards;

import player.Player;
import game.Game;
import enums.TroopType;
import enums.CardRarity;

/**
 * Represents a troop card in the card game.
 * Shows the use of inheritance and polymorphism(OOP)
 */
public class TroopCard  extends Card{
    private int power;
    private TroopType type;
    private CardRarity rarity;
    private int elixirCost;

    public TroopCard(String name, int power, TroopType type, CardRarity rarity, int elixirCost) {
        super(name, "Troop with power " + power);
        this.power = power;
        this.type = type;
        this.rarity = rarity;
        this.elixirCost = elixirCost;
    }

    //getters
    public int getPower() {
        return power;
    }

    public TroopType getType() {
        return type;
    }

    public CardRarity getRarity() {
        return rarity;
    }

    public int getElixirCost() {
        return elixirCost;
    }

    @Override
    public boolean applyEffect(Player player, Game game) {
        //checking if there is enough elixir to play
        if (!player.spendElixir(elixirCost)) {
            System.out.println(player.getName() + " does not have enough elixir to play. You need "
                    + elixirCost + " elixir.");
            return false;
        }

        //the troop stays on the table, so it is not put into the discard pile
        player.addTroop(this);
        System.out.println(player.getName() + " played troop card: " + getName() +
                " with elixir cost " + elixirCost);
        return true;
    }

    @Override
    public String getCardType() {
        return type.getEmoji() + " Troop";
    }

    @Override
    public String getInfo() {
        return String.format("[%s] %s %s - Power: %d, Elixir Cost: %d", getCardType(),
                rarity.getSymbol(), getName(), power, elixirCost);
    }

    @Override
    public String toString() {
        return getName() + " (" + type.getDescription() +", Power: " + power + ")";
    }
}
