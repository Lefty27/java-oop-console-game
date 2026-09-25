package cards.troops;

import cards.TroopCard;
import enums.TroopType;
import enums.CardRarity;

/**
 * Valkyrie - strong mid-tier melee troop.
 */
public class Valkyrie extends TroopCard {

    public Valkyrie() {
        super(
            "Valkyrie",
            6,
            TroopType.MELEE,
            CardRarity.RARE,
            4
        );
    }
}
