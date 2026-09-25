package cards.spells;

import cards.SpellCard;
import player.Player;
import game.Game;
import enums.CardRarity;
import enums.SpellTargetType;

/**
 * Heal - spell that restores health points to the player.
 */
public class Heal extends SpellCard {

    public Heal() {
        super(
            "Heal",
            "Restores 2 health points",
            0,  // No power bonus
            CardRarity.RARE,
            3,
            SpellTargetType.BOTH
        );
    }

    //Heal works immediately instead of being saved for a battle,
    //so it goes straight to the discard pile
    @Override
    public boolean applyEffect(Player player, Game game) {
        if (!player.spendElixir(getElixirCost())) {
            System.out.println(player.getName() + " Not enough elixir!");
            return false;
        }

        player.heal(2);
        System.out.println(player.getName() + " used Heal spell and restored 2 HP!");
        game.discard(this);
        return true;
    }
}
