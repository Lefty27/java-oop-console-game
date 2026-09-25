package cards.troops;

import cards.TroopCard;
import enums.TroopType;
import enums.CardRarity;

/**
 * Goblin Barrel - balanced common ranged troop.
 */
public class GoblinBarrel extends TroopCard {

    public GoblinBarrel() {
        super(
            "Goblin Barrel",
            3,
            TroopType.RANGED,
            CardRarity.COMMON,
            3
        );
    }
}
