package cards.troops;

import cards.TroopCard;
import enums.TroopType;
import enums.CardRarity;

/**
 * Giant - a powerful melee troop card.
 */
public class Giant extends TroopCard {

    public Giant() {
        super(
                "Giant",
                5,
                TroopType.MELEE,
                CardRarity.RARE,       // Rare card
                5                      // Higher cost
        );
    }
}