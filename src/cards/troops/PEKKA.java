package cards.troops;

import cards.TroopCard;
import enums.TroopType;
import enums.CardRarity;

/**
 * P.E.K.K.A - powerful epic melee troop with high cost.
 */
public class PEKKA extends TroopCard {

    public PEKKA() {
        super(
            "P.E.K.K.A",
            8,
            TroopType.MELEE,
            CardRarity.EPIC,
            7
        );
    }
}
