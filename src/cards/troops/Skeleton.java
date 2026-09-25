package cards.troops;

import cards.TroopCard;
import enums.TroopType;
import enums.CardRarity;

/**
 * Skeleton - cheapest troop card for quick power boost.
 */
public class Skeleton extends TroopCard {

    public Skeleton() {
        super(
            "Skeleton",
            1,
            TroopType.MELEE,
            CardRarity.COMMON,
            1
        );
    }
}
