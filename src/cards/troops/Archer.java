package cards.troops;

import cards.TroopCard;
import enums.TroopType;
import enums.CardRarity;

/**
 * Archer - long range.
 */
public class Archer extends TroopCard {

    public Archer() {
        super(
                "Archer",
                2,
                TroopType.RANGED,      // Long range and flying attack type
                CardRarity.COMMON,
                3
        );
    }
}