package cards.monsters;

import cards.MonsterCard;

/**
 * Goblin - weak monster for early game.
 */
public class Goblin extends MonsterCard {

    public Goblin() {
        super(
            "Goblin",
            3,
            5,
            "Lose 1 level"
        );
    }
}
