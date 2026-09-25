package game;

import player.Player;
import cards.Card;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Represents the game state and logic for the card game.
 */

public class Game {
    private static final int HAND_LIMIT = 7;
    private static final int WINNING_LEVEL = 10;
    private static final int LEVEL_PRICE = 10;

    private List<Player> players;
    private Deck deck;
    private int currentPlayerIndex;
    private int turnNumber;
    private boolean gameOver;
    private Player winner;
    private Scanner scanner;

    //the scanner comes from Main so the whole game reads from one input stream
    public Game(Scanner scanner) {
        this.players = new ArrayList<>();
        this.deck = new Deck();
        this.currentPlayerIndex = 0;
        this.turnNumber = 0;
        this.gameOver = false;
        this.winner = null;
        this.scanner = scanner;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void addPlayer(Player player) {
        players.add(player);
        System.out.println("✅Player added: " + player.getName());
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    //used by cards and by the battle to put a spent card into the discard pile
    public void discard(Card card) {
        deck.addToDiscard(card);
    }

    public void start() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║   CLASH ROYALE MUNCHKIN GAME     ║");
        System.out.println("╚══════════════════════════════════╝\n");

        if (players.size() < 2) {
            System.out.println("❌ You need minimum 2 players!");
            return;
        }

        System.out.println("Players:");
        for (int i = 0; i < players.size(); i++) {
            System.out.println(" " + (i + 1) + ". " + players.get(i).getName());
        }

        deck.initializeStandardDeck();

        //monsters are not dealt into an opening hand - nobody can fight one on turn 1,
        //so they are put aside and shuffled back in afterwards
        List<Card> setAside = new ArrayList<>();

        for (Player player : players) {
            int dealt = 0;
            while (dealt < 5) {
                Card card = deck.draw();
                if (card == null) {
                    break;
                }
                if (card.triggersOnDraw()) {
                    setAside.add(card);
                } else {
                    player.drawCard(card);
                    dealt++;
                }
            }
            System.out.println("✅ " + player.getName() + " drew " + dealt + " cards to start.");
        }

        for (Card card : setAside) {
            deck.addCard(card);
        }
        if (!setAside.isEmpty()) {
            deck.shuffle();
        }

        System.out.println("\n🎮 Let the game begin!");
        System.out.println("=====================================\n");
        System.out.println("Goal: Reach level " + WINNING_LEVEL + " to win the game!\n");
        System.out.println("=====================================\n");

        gameLoop();
    }

    private void gameLoop() {
        while (!gameOver) {
            Player currentPlayer = getCurrentPlayer();

            if (!currentPlayer.isAlive()) {
                nextPlayer();
                continue;
            }

            playTurn(currentPlayer);

            if (checkWinCondition()) {
                gameOver = true;
                announceWinner();
                break;
            }

            if (checkAllPlayersDead()) {
                System.out.println("⚠️ All players have been defeated. Draw!");
                gameOver = true;
                break;
            }

            nextPlayer();
        }
    }

    private void playTurn(Player player) {
        turnNumber++;

        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("  TURN " + turnNumber + " - " + player.getName());
        System.out.println("╚════════════════════════════════════╝\n");

        phaseRegeneration(player);
        phaseDrawCard(player);

        //a lost battle can eliminate the player before the action phase
        if (player.isAlive()) {
            phaseActions(player);
            phaseEndTurn(player);
        }
    }

    private void phaseRegeneration(Player player) {
        System.out.println("\n--- ⚡Regeneration phase ---");
        player.addElixir(3);
        System.out.println(" Elixir: " + player.getElixir() + "/" + player.getMaxElixir() + " 💧");

        if (player.getHealth() < player.getMaxHealth()) {
            player.heal(2);
        }
        System.out.println();
    }

    private void phaseDrawCard(Player player) {
        System.out.println("\n---🎴 Draw Card phase ---");
        Card card = deck.draw();

        if (card == null) {
            System.out.println(" No cards left to draw.");
            return;
        }

        System.out.println(" You drew: " + card.getInfo());

        //monsters attack immediately, they never enter the hand
        if (card.triggersOnDraw()) {
            card.applyEffect(player, this);
            deck.addToDiscard(card);
        } else {
            player.drawCard(card);
            System.out.println(" Card added to your hand.");
        }
        System.out.println();
    }

    private void phaseActions(Player player) {
        System.out.println("\n--- 🎯 Action phase ---");
        player.displayStatus();

        boolean continueTurn = true;

        while (continueTurn && player.isAlive()) {
            System.out.println("Actions:");
            System.out.println("    1. Play a card from hand");
            System.out.println("    2. Show status");
            System.out.println("    3. Buy level (" + LEVEL_PRICE + "💰)");
            System.out.println("    4. End turn");
            System.out.print("Choose an action (1-4): ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    playCardFromHand(player);
                    break;
                case "2":
                    player.displayStatus();
                    break;
                case "3":
                    buyLevel(player);
                    break;
                case "4":
                    continueTurn = false;
                    break;
                default:
                    System.out.println("❌ Invalid action. Please choose again.");
            }

            if (player.getLevel() >= WINNING_LEVEL) {
                continueTurn = false;
            }
        }
    }

    private void playCardFromHand(Player player) {
        List<Card> hand = player.getHand();

        if (hand.isEmpty()) {
            System.out.println("⚠️ Your hand is empty!");
            return;
        }

        System.out.println("Your hand:");
        for (int i = 0; i < hand.size(); i++) {
            System.out.println(" " + (i + 1) + ". " + hand.get(i).getInfo());
        }

        System.out.print("\nChoose a card (0 - cancel): ");
        String input = scanner.nextLine().trim();

        try {
            int choice = Integer.parseInt(input);

            if (choice == 0) {
                return;
            }

            if (choice < 1 || choice > hand.size()) {
                System.out.println("❌ Invalid choice.");
                return;
            }

            Card card = hand.get(choice - 1);

            //the card leaves the hand only if it was really played;
            //where it goes next (table or discard pile) is decided by the card itself
            if (card.applyEffect(player, this)) {
                player.removeCard(card);
            }

        } catch (NumberFormatException e) {
            System.out.println("❌ Choose a number!");
        }
    }

    private void buyLevel(Player player) {
        if (player.spendGold(LEVEL_PRICE)) {
            player.addLevel(1);
            System.out.println("✅ " + player.getName() + " bought a level!");
        }
    }

    private void phaseEndTurn(Player player) {
        System.out.println("🔚 End Turn phase " + player.getName());

        while (player.getHand().size() > HAND_LIMIT) {
            List<Card> hand = player.getHand();

            System.out.println("⚠️ You have " + hand.size() + " cards, the limit is " + HAND_LIMIT + ".");
            for (int i = 0; i < hand.size(); i++) {
                System.out.println(" " + (i + 1) + ". " + hand.get(i).getInfo());
            }
            System.out.print("Choose a card to discard: ");

            String input = scanner.nextLine().trim();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Choose a number!");
                continue;
            }

            if (choice < 1 || choice > hand.size()) {
                System.out.println("❌ Invalid choice.");
                continue;
            }

            Card removed = hand.get(choice - 1);
            player.removeCard(removed);
            deck.addToDiscard(removed);
            System.out.println(" Discarded: " + removed.getName());
        }

        System.out.println("=====================================\n");
    }

    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();

        int skipCount = 0;
        while (!getCurrentPlayer().isAlive() && skipCount < players.size()) {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            skipCount++;
        }
    }

    private boolean checkWinCondition() {
        for (Player player : players) {
            if (player.getLevel() >= WINNING_LEVEL && player.isAlive()) {
                winner = player;
                return true;
            }
        }
        return false;
    }

    private boolean checkAllPlayersDead() {
        for (Player player : players) {
            if (player.isAlive()) {
                return false;
            }
        }
        return true;
    }

    private void announceWinner() {
        System.out.println("\n╔═══════════════════════════════╗");
        System.out.println("║          GAME OVER!           ║");
        System.out.println("╚═══════════════════════════════╝\n");

        if (winner != null) {
            System.out.println("🏆 Winner: " + winner.getName() + " 🏆");
            System.out.println("Level: " + winner.getLevel() + " ⭐");
            System.out.println("Gold: " + winner.getGold() + " 💰");
            System.out.println("Health: " + winner.getHealth() + "❤️");
        }

        System.out.println("\nFinal results:");
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            String status = p.isAlive() ? "✅" : "💀";
            System.out.println(" " + (i + 1) + ". " + status + " " + p.toString());
        }
    }
}
