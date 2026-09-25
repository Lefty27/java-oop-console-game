package cards.monsters;

import cards.MonsterCard;
import enums.PenaltyType;
import enums.TroopType;

/**
 * Goblin - weak monster for early game.
 */
public class Goblin extends MonsterCard {

    public Goblin() {
        super(
            "Goblin",
            3,
            5,
            PenaltyType.LOSE_LEVEL,
            1,
            TroopType.MELEE
        );
    }
}
