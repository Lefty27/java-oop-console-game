package cards.monsters;

import cards.MonsterCard;
import enums.PenaltyType;
import enums.TroopType;

/**
 * Dragon - powerful flying monster.
 * Ground-only spells cannot be used against it.
 */

public class Dragon extends MonsterCard {

    public Dragon() {
        super(
            "Dragon",
            8,
            15,
            PenaltyType.TAKE_DAMAGE,
            5,
            TroopType.FLYING
        );
    }
}
