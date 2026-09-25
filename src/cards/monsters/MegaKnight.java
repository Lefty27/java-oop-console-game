package cards.monsters;

import cards.MonsterCard;
import enums.PenaltyType;
import enums.TroopType;

/**
 * Mega Knight - very powerful boss monster.
 */

public class MegaKnight extends MonsterCard {

    public MegaKnight() {
        super(
            "Mega Knight",
            12,
            25,
            PenaltyType.LOSE_TROOP,
            1,
            TroopType.MELEE
        );
    }
}