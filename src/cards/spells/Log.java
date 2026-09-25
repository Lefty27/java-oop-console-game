package cards.spells;

import cards.SpellCard;
import enums.CardRarity;
import enums.SpellTargetType;

/**
 * Log - spell that rolls through ground troops only.
 */
public class Log extends SpellCard {

    public Log() {
        super(
            "Log",
            "Rolls through ground troops",
            2,
            CardRarity.COMMON,
            2,
            SpellTargetType.GROUND_ONLY
        );
    }
}
