package cards.spells;

import cards.SpellCard;
import enums.CardRarity;
import enums.SpellTargetType;

/**
 * Fireball - offensive spell that can target all troop types.
 */
public class Fireball extends SpellCard {

    public Fireball() {
        super (
            "Fireball",
            "Deals damage to both ground and air type targets",
            4,
            CardRarity.RARE,
            3,
            SpellTargetType.BOTH
        );
    }
}