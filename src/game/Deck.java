package game;

import cards.Card;
import cards.troops.*;
import cards.monsters.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a deck of cards in the card game.
 */

public class Deck {
    private List<Card> cards;
    private List<Card> discard;

    public Deck() {
        this.cards = new ArrayList<>();
        this.discard = new ArrayList<>();
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public void shuffle() {
        Collections.shuffle(cards);
        System.out.println("\uD83D\uDD00Deck shuffled!");
    }

    public Card draw() {
        if (cards.isEmpty()) {
            if (discard.isEmpty()) {
                System.out.println("⚠️The deck is empty!");
                return null;
            }
            reshuffleDiscard();
        }

        Card drawn = cards.remove(0);
        System.out.println("\uD83C\uDFB4Card drawn: " + drawn.getName());
        return drawn;
    }

    public void addToDiscard(Card card) {
        discard.add(card);
    }

    private void reshuffleDiscard() {
        System.out.println("\uD83D\uDD00Reshuffling discard pile into deck...");
        cards.addAll(discard);
        discard.clear();
        shuffle();
    }

    public boolean isEmpty() {
        return cards.isEmpty() && discard.isEmpty();
    }

    public int size() {
        return cards.size();
    }

    public int totalSize() {
        return cards.size() + discard.size();
    }

    public void initializeStandardDeck() {
        System.out.println("\uD83D\uDCD6Initializing standard deck...");

        // Adding some TroopCards
        for (int i = 0; i < 5; i++) {
            addCard(new Knight());
        }

        for (int i = 0; i < 5; i++) {
            addCard(new Archer());
        }

        for (int i = 0; i < 3; i++) {
            addCard(new Giant());
        }

        // Adding some MonsterCards
        for (int i = 0; i < 7; i++) {
            addCard(new Goblin());
        }

        for (int i = 0; i < 5; i++) {
            addCard(new Dragon());
        }

        for (int i = 0; i < 3; i++) {
            addCard(new MegaKnight());
        }
        

        System.out.println("\uD83D\uDCD6Standard deck initialized with " + size() + " cards.");
        shuffle();
    }

    public void displayStatus() {
        System.out.println("\n================================");
        System.out.println("Deck Status");
        System.out.println("=================================");
        System.out.println("Cards in Deck: " + cards.size());
        System.out.println("Cards in Discard Pile: " + discard.size());
        System.out.println("Total Cards: " + totalSize());
        System.out.println("=================================\n");
    }
}
