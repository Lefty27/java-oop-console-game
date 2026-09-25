package game;

import cards.Card;
import cards.TroopCard;
import cards.SpellCard;
import cards.MonsterCard;
import cards.troops.*;
import cards.monsters.*;
import cards.spells.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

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

        // Adding TroopCards (31 total - 57.4%)
        // COMMON troops (28 cards)
        for (int i = 0; i < 8; i++) {
            addCard(new Skeleton());
        }

        for (int i = 0; i < 7; i++) {
            addCard(new Knight());
        }

        for (int i = 0; i < 7; i++) {
            addCard(new Archer());
        }

        for (int i = 0; i < 6; i++) {
            addCard(new GoblinBarrel());
        }

        // RARE troops (8 cards)
        for (int i = 0; i < 4; i++) {
            addCard(new Giant());
        }

        for (int i = 0; i < 4; i++) {
            addCard(new Valkyrie());
        }

        // EPIC troops (3 cards)
        for (int i = 0; i < 3; i++) {
            addCard(new PEKKA());
        }

        // Adding SpellCards (13 total - 24.1%)
        // COMMON spells (10 cards)
        for (int i = 0; i < 6; i++) {
            addCard(new Log());
        }

        for (int i = 0; i < 4; i++) {
            addCard(new Fireball());
        }

        // RARE spells (3 cards)
        for (int i = 0; i < 3; i++) {
            addCard(new Heal());
        }

        // Adding MonsterCards (10 total - 18.5%)
        // COMMON monsters (5 cards)
        for (int i = 0; i < 5; i++) {
            addCard(new Goblin());
        }

        // RARE monsters (3 cards)
        for (int i = 0; i < 3; i++) {
            addCard(new Dragon());
        }

        // EPIC monsters (2 cards)
        for (int i = 0; i < 2; i++) {
            addCard(new MegaKnight());
        }
        

        System.out.println("\uD83D\uDCD6Standard deck initialized with " + size() + " cards.");
        printComposition();
        shuffle();
    }

    //counted from the real deck so the numbers cannot go out of date
    private void printComposition() {
        int troops = 0;
        int spells = 0;
        int monsters = 0;

        for (Card card : cards) {
            if (card instanceof TroopCard) {
                troops++;
            } else if (card instanceof SpellCard) {
                spells++;
            } else if (card instanceof MonsterCard) {
                monsters++;
            }
        }

        int total = cards.size();
        //Locale.US keeps the decimal point the same on any machine
        System.out.printf(Locale.US, "  Troops: %d (%.1f%%), Spells: %d (%.1f%%), Monsters: %d (%.1f%%)%n",
                troops, percent(troops, total),
                spells, percent(spells, total),
                monsters, percent(monsters, total));
    }

    private double percent(int part, int total) {
        return total == 0 ? 0 : part * 100.0 / total;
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
