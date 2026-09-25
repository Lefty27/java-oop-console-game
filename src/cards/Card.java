package cards;

import player.Player;
import game.Game;

public abstract class Card {
    private String name;
    private String description;

    public Card(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    //Polymorphic method to play the card.
    //Returns true if the card was really played, false if it could not be
    //(for example not enough elixir) - then it stays in the player's hand.

    public abstract boolean applyEffect(Player player, Game game);

    //Monsters are fought the moment they are drawn, all other cards go to the hand
    public boolean triggersOnDraw() {
        return false;
    }

    //Type of the card
    public abstract String getCardType();

    //Get full info about the card
    public String getInfo() {
        return String.format("[%s] %s - %s", getCardType(), name, description);
    }

    @Override
    public String toString() {
        return name;
    }
}
