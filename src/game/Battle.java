package game;

import player.Player;
import cards.MonsterCard;
import cards.SpellCard;
import cards.TroopCard;
import enums.SpellTargetType;
import enums.TroopType;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Battle system based on Munchkin card game mechanics.
 * Player fights a monster, others can help or interfere.
 */
public class Battle {
    private Player currentPlayer;    // Who is fighting the monster
    private MonsterCard monster;     // The monster being fought
    private Game game;               // For access to other players

    private List<Player> helpers;    // Who is helping
    private int totalPowerBonus;     // Bonuses from help/spells
    private Scanner scanner;

    public Battle(Player player, MonsterCard monster, Game game, Scanner scanner) {
        this.currentPlayer = player;
        this.monster = monster;
        this.game = game;
        this.helpers = new ArrayList<>();
        this.totalPowerBonus = 0;
        this.scanner = scanner;
    }

    public void startBattle() {
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║     BATTLE WITH MONSTER        ║");
        System.out.println("╚════════════════════════════════╝");

        displayBattleInfo();

        // PHASE 1: Help from other players
        phaseAskForHelp();

        // PHASE 2: Using spells
        phaseUseSpells();

        // PHASE 3: Interference from opponents
        phaseInterference();

        // PHASE 4: Battle resolution
        resolveBattle();
    }

    private void displayBattleInfo() {
        System.out.println("\n" + currentPlayer.getName() + " is fighting " + monster.getName() + "!");
        System.out.println("Player power: " + currentPlayer.calcTotalPower() + " ⚔️");
        System.out.println("Monster level: " + monster.getLevel() + " " + monster.getType().getEmoji());
        System.out.println("Reward: " + monster.getGoldReward() + "💰 + " + monster.getLevelReward() + " level");
        System.out.println("Penalty for defeat: " + monster.getPenaltyDescription());
        System.out.println("Helpers share both the gold and the penalty.");
    }

    //a ground-only spell is useless against a flying monster
    private boolean canUseAgainstMonster(SpellCard spell) {
        return !(spell.getTargetType() == SpellTargetType.GROUND_ONLY
                && monster.getType() == TroopType.FLYING);
    }

    private void phaseAskForHelp() {
        System.out.println("\n🤝 HELP PHASE");

        for (Player other : game.getPlayers()) {
            if (other == currentPlayer || !other.isAlive()) {
                continue;
            }

            System.out.println("\n" + other.getName() + ", do you want to help " + currentPlayer.getName() + "?");
            System.out.println("Your power: " + other.calcTotalPower());
            System.out.println("If the battle is lost you take the penalty too: " + monster.getPenaltyDescription());
            System.out.println("1. Help (share the reward and the risk)");
            System.out.println("2. Refuse");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                helpers.add(other);
                System.out.println("✅ " + other.getName() + " helps in battle!");
            } else {
                System.out.println("❌ " + other.getName() + " refuses to help.");
            }
        }

        if (!helpers.isEmpty()) {
            System.out.println("\n👥 Helpers: ");
            for (Player helper : helpers) {
                System.out.println("  - " + helper.getName() + " (Power: " + helper.calcTotalPower() + ")");
            }
        }
    }

    private void phaseUseSpells() {
        System.out.println("\n⚡ SPELL PHASE");

        if (currentPlayer.getSpells().isEmpty()) {
            System.out.println(currentPlayer.getName() + " has no spells.");
            return;
        }

        boolean continueUsing = true;

        while (continueUsing) {
            List<SpellCard> spells = currentPlayer.getSpells(); // fresh copy each iteration
            if (spells.isEmpty()) break;

            System.out.println("\n" + currentPlayer.getName() + "'s spells:");
            for (int i = 0; i < spells.size(); i++) {
                SpellCard spell = spells.get(i);
                String note = canUseAgainstMonster(spell) ? "" : "  (cannot hit a flying monster)";
                System.out.println((i + 1) + ". " + spell.getName() +
                    " (Bonus: +" + spell.getPowerBonus() + ", Elixir: " + spell.getElixirCost() + ")" + note);
            }
            System.out.println("0. Don't use");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();

            try {
                int index = Integer.parseInt(choice);

                if (index == 0) {
                    continueUsing = false;
                } else if (index > 0 && index <= spells.size()) {
                    SpellCard spell = spells.get(index - 1);

                    if (!canUseAgainstMonster(spell)) {
                        System.out.println("❌ " + spell.getName() + " only hits ground targets.");
                    } else if (currentPlayer.spendElixir(spell.getElixirCost())) {
                        totalPowerBonus += spell.getPowerBonus();
                        currentPlayer.removeSpell(spell);
                        game.discard(spell);
                        System.out.println("✨ Spell used! Power bonus: +" + spell.getPowerBonus());
                    } else {
                        System.out.println("❌ Not enough elixir!");
                    }
                } else {
                    System.out.println("❌ Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Enter a number!");
            }
        }
    }

    private void phaseInterference() {
        System.out.println("\n😈 INTERFERENCE PHASE");

        for (Player other : game.getPlayers()) {
            if (other == currentPlayer || !other.isAlive() || helpers.contains(other)) {
                continue;
            }

            List<SpellCard> spells = other.getSpells(); // fresh copy
            if (spells.isEmpty()) {
                continue;
            }

            System.out.println("\n" + other.getName() + ", do you want to interfere with " + currentPlayer.getName() + "?");
            System.out.println("Your spells:");
            for (int i = 0; i < spells.size(); i++) {
                SpellCard spell = spells.get(i);
                System.out.println((i + 1) + ". " + spell.getName() +
                    " (Will boost monster by +" + spell.getPowerBonus() + ")");
            }
            System.out.println("0. Don't interfere");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();

            try {
                int index = Integer.parseInt(choice);

                if (index > 0 && index <= spells.size()) {
                    SpellCard spell = spells.get(index - 1);

                    if (!canUseAgainstMonster(spell)) {
                        System.out.println("❌ " + spell.getName() + " does not work on a flying monster.");
                    } else if (other.spendElixir(spell.getElixirCost())) {
                        totalPowerBonus -= spell.getPowerBonus(); // Negative bonus
                        other.removeSpell(spell);
                        game.discard(spell);
                        System.out.println("😈 " + other.getName() + " boosts the monster by +" + spell.getPowerBonus() + "!");
                    } else {
                        System.out.println("❌ Not enough elixir!");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Enter a number!");
            }
        }
    }

    private void resolveBattle() {
        System.out.println("\n⚔️ BATTLE RESOLUTION");
        System.out.println("════════════════════════════════");

        int playerPower = currentPlayer.calcTotalPower();
        System.out.println(currentPlayer.getName() + " base power: " + playerPower);

        // Add helpers' power
        for (Player helper : helpers) {
            int helperPower = helper.calcTotalPower();
            playerPower += helperPower;
            System.out.println("+ " + helper.getName() + ": " + helperPower);
        }

        // Add bonuses/penalties
        if (totalPowerBonus != 0) {
            System.out.println("Spell bonuses: " + (totalPowerBonus > 0 ? "+" : "") + totalPowerBonus);
            playerPower += totalPowerBonus;
        }

        int monsterPower = monster.getLevel();

        System.out.println("════════════════════════════════");
        System.out.println("Total player power: " + playerPower + " ⚔️");
        System.out.println("Monster power: " + monsterPower + " 👹");
        System.out.println("════════════════════════════════");

        if (playerPower >= monsterPower) {
            victory();
        } else {
            defeat();
        }
    }

    private void victory() {
        System.out.println("\n🎉 VICTORY! 🎉");
        System.out.println(currentPlayer.getName() + " defeats " + monster.getName() + "!");

        // Reward for main player
        currentPlayer.addLevel(monster.getLevelReward());

        // Distribute gold reward
        int totalGold = monster.getGoldReward();
        int participants = helpers.size() + 1;
        int goldPerPerson = totalGold / participants;

        currentPlayer.addGold(goldPerPerson);

        for (Player helper : helpers) {
            helper.addGold(goldPerPerson);
            System.out.println(helper.getName() + " receives " + goldPerPerson + "💰 for helping!");
        }
    }

    private void defeat() {
        System.out.println("\n💀 DEFEAT! 💀");
        System.out.println(currentPlayer.getName() + " loses to " + monster.getName() + "!");
        System.out.println("Penalty: " + monster.getPenaltyDescription());

        applyPenalty(currentPlayer);

        // helpers shared the reward, so they share the penalty as well
        for (Player helper : helpers) {
            System.out.println(helper.getName() + " also takes the penalty for helping.");
            applyPenalty(helper);
        }
    }

    //the penalty is decided by the enum, no text parsing
    private void applyPenalty(Player player) {
        switch (monster.getPenaltyType()) {
            case LOSE_LEVEL:
                player.loseLevel(monster.getPenaltyAmount());
                break;
            case TAKE_DAMAGE:
                player.takeDamage(monster.getPenaltyAmount());
                break;
            case LOSE_TROOP:
                List<TroopCard> troops = player.getTroops();
                if (troops.isEmpty()) {
                    System.out.println(player.getName() + " has no troops to lose.");
                } else {
                    TroopCard lost = troops.get(0);
                    player.removeTroop(lost);
                    game.discard(lost);
                }
                break;
        }
    }
}
