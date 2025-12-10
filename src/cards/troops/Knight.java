package cards.troops;

import cards.TroopCard;
import enums.TroopType;
import enums.CardRarity;

/**
 * Knight is basic troop card with melee attack type.
 */

public class Knight extends TroopCard{

    public Knight() {
        super("Knight",
                4,
                TroopType.MELEE,
                CardRarity.COMMON,
                3);
    }
}
