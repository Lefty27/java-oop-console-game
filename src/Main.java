import game.Game;
import player.Player;
import java.util.Scanner;

/**
 * Main class to start the card game.
 */

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║         Welcome to                 ║");
        System.out.println("║   CLASH ROYALE MUNCHKIN!           ║");
        System.out.println("╚════════════════════════════════════╝\n");

        System.out.println("Rules:");
        System.out.println("  🎯 Goal: Be first to reach level 10!");
        System.out.println("  Elixir refills each turn (max 10⚗️)");
        System.out.println("  💰 You can spend gold on levels");
        System.out.println("  👹 Fight monsters to gain levels and gold");
        System.out.println("  ⚔️ Summon troops to level up your power!\n");

        System.out.println("Enter number of players (2-4): ");
        int playerCount = getNumberInput(scanner, 2, 4);

        Game game = new Game(scanner);

        for (int i = 1; i <= playerCount; i++) {
            System.out.print("Enter name for Player " + i + ": ");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                name = "Player" + i;
            }

            Player player = new Player(name);
            game.addPlayer(player);
        }

        System.out.println("\nStarting the game...\n");
        System.out.println("Press enter to begin!");
        scanner.nextLine();

        game.start();

        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   Thank you for playing!           ║");
        System.out.println("╚════════════════════════════════════╝\n");

        scanner.close();
    }

    private static int getNumberInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine();
                int number = Integer.parseInt(input);

                if (number >= min && number <= max) {
                   return number;
                } else {
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number between " + min + " and " + max + ": ");
            }
        }
    }
}
