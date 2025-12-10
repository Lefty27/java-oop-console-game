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
    private List<Player> players;
    private Deck deck;
    private int currentPlayerIndex;
    private int turnNumber;
    private boolean gameOver;
    private Scanner scanner;

    public Game() {
        this.players = new ArrayList<>();
        this.deck = new Deck();
        this.currentPlayerIndex = 0;
        this.turnNumber = 1;
        this.gameOver = false;
        this.scanner = new Scanner(System.in);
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

    public void start() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║   CLASH ROYALE MUNCHKIN GAME       ║");
        System.out.println("╚════════════════════════════════════╝\n");

        if (players.size() < 2) {
            System.out.println("❌ Нужно минимум 2 игрока!");
            return;
        }

        System.out.println("Players:");
        for (int i = 0; i < players.size(); i++) {
            System.out.println(" " + (i + 1) + ". " + players.get(i).getName());
        }

        deck.initializeStandardDeck();

        System.out.println("\n🃏 Deck initialized with standard cards.");
        for (Player player : players) {
            for (int i = 0; i < 5; i++) {
                Card card = deck.draw();
                if (card != null) {
                    player.drawCard(card);
                }
            }
            System.out.println("✅ " + player.getName() + " drew 5 cards to start.");
        }

        System.out.println("\n🎮 Let the game begin!");
        System.out.println("=====================================\n");
        System.out.println("Goal: Reach level 10 to win the game!\n");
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
                System.out.println("⚠️ All players have been defeated. Draw!.");
                gameOver = true;
                break;
            }

            nextPlayer();
        }

        scanner.close();
    }

    private void playTurn(Player player) {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║  ХОД " + turnNumber + " - " + player.getName() + " ║");
        System.out.println("╚════════════════════════════════════╝\n");

        phaseRegeneration(player);
        phaseDrawCard(player);
        phaseActions(player);
        phaseEndTurn(player);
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
        System.out.println("\n--- \uD83C\uDFB4 Draw Card phase ---");
        Card card = deck.draw();
        if (card != null) {
            System.out.println(" You drew: " + card.getInfo());
            System.out.println(" Activating the card!");
            card.applyEffect(player, this);
            deck.addToDiscard(card);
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
            System.out.println("    Show status");
            System.out.println("    3. Buy level (10\uD83D\uDCB0)");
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

            if (player.getLevel() >= 10) {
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

        System.out.println("\nChoose a chard (0 - cancel): ");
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
            player.removeCard(card);
            card.applyEffect(player, this);
            deck.addToDiscard(card);

        } catch (NumberFormatException e) {
            System.out.println("❌ Choose a number!");
        }
    }

    private void buyLevel(Player player) {
        if (player.spendGold(10)) {
            player.addLevel(1);
            System.out.println("✅ " + player.getName() + " bought a level!");
        }
    }

    private void phaseEndTurn(Player player) {
        System.out.println("🔚 End Turn phase " + player.getName());

        List<Card> hand = player.getHand();
        while (hand.size() > 7) {
            System.out.println("⚠️ You have more than 7 cards. Discard a card:");
            Card removed = hand.remove(hand.size() - 1);
            player.removeCard(removed);
            deck.addToDiscard(removed);
            System.out.println(" Discarded: " + removed.getName());
        }

        System.out.println("=====================================\n");
    }

    private void nextPlayer() {
        turnNumber++;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();

        int skipCount = 0;
        while (!getCurrentPlayer().isAlive() && skipCount < players.size()) {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            skipCount++;
        }
    }

    private boolean checkWinCondition() {
        for (Player player : players) {
            if (player.getLevel() >= 10 && player.isAlive()) {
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
        System.out.println("\n╔═════════════════════════════╗");
        System.out.println("║          GAME OVER!           ║");
        System.out.println("╚═══════════════════════════════╝\n");

        Player winner = null;
        int maxLevel = 0;

        for (Player player : players) {
            if (player.isAlive() && player.getLevel() > maxLevel) {
                maxLevel = player.getLevel();
                winner = player;
            }
        }

        if (winner != null) {
            System.out.println("🏆 Winner: " + winner.getName() + " 🏆");
            System.out.println("Level: " + winner.getLevel() + " ⭐");
            System.out.println("Gold: " + winner.getGold() + " 💰");
            System.out.println("Health: " + winner.getHealth() + "❤️");

            System.out.println("\n🎉 Congratulations " + winner.getName() + "! You have won the game! 🎉");
        }

        System.out.println("Final results:");
        for (int i = 0; i< players.size(); i++) {
            Player p = players.get(i);
            String status = p.isAlive() ? "✅" : "💀";
            System.out.println(" " + (i + 1) + ". " + status + " " + p.toString());
        }
    }
}
