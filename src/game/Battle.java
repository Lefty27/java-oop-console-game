package game;

import player.Player;
import cards.MonsterCard;
import cards.SpellCard;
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
    
    public Battle(Player player, MonsterCard monster, Game game) {
        this.currentPlayer = player;
        this.monster = monster;
        this.game = game;
        this.helpers = new ArrayList<>();
        this.totalPowerBonus = 0;
        this.scanner = new Scanner(System.in);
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
        System.out.println("Monster level: " + monster.getLevel() + " 👹");
        System.out.println("Reward: " + monster.getGoldReward() + "💰 + " + monster.getLevelReward() + " level");
        System.out.println("Penalty for defeat: " + monster.getPenaltyDescription());
    }
    
    private void phaseAskForHelp() {
        System.out.println("\n🤝 HELP PHASE");
        
        for (Player other : game.getPlayers()) {
            if (other == currentPlayer || !other.isAlive()) {
                continue;
            }
            
            System.out.println("\n" + other.getName() + ", do you want to help " + currentPlayer.getName() + "?");
            System.out.println("Your power: " + other.calcTotalPower());
            System.out.println("Reward will be shared among helpers.");
            System.out.println("1. Help (get part of the reward)");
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
        
        List<SpellCard> spells = currentPlayer.getSpells();
        if (spells.isEmpty()) {
            System.out.println(currentPlayer.getName() + " has no spells.");
            return;
        }
        
        boolean continueUsing = true;
        
        while (continueUsing && !spells.isEmpty()) {
            System.out.println("\n" + currentPlayer.getName() + "'s spells:");
            for (int i = 0; i < spells.size(); i++) {
                SpellCard spell = spells.get(i);
                System.out.println((i + 1) + ". " + spell.getName() + 
                    " (Bonus: +" + spell.getPowerBonus() + ", Elixir: " + spell.getElixirCost() + ")");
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
                    
                    if (currentPlayer.spendElixir(spell.getElixirCost())) {
                        totalPowerBonus += spell.getPowerBonus();
                        currentPlayer.removeSpell(spell);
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
            
            List<SpellCard> spells = other.getSpells();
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
                    
                    if (other.spendElixir(spell.getElixirCost())) {
                        totalPowerBonus -= spell.getPowerBonus(); // Negative bonus
                        other.removeSpell(spell);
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
        System.out.println(currentPlayer.getName() + " receives " + goldPerPerson + "💰");
        
        for (Player helper : helpers) {
            helper.addGold(goldPerPerson);
            System.out.println(helper.getName() + " receives " + goldPerPerson + "💰 for helping!");
        }
    }
    
    private void defeat() {
        System.out.println("\n💀 DEFEAT! 💀");
        System.out.println(currentPlayer.getName() + " loses to " + monster.getName() + "!");
        System.out.println("Penalty: " + monster.getPenaltyDescription());
        
        // Apply penalty only to main player
        // (helpers don't suffer)
        applyPenalty(currentPlayer, monster.getPenaltyDescription());
    }
    
    private void applyPenalty(Player player, String penaltyDescription) {
        if (penaltyDescription.contains("level")) {
            int levels = extractNumber(penaltyDescription);
            player.loseLevel(levels);
        } else if (penaltyDescription.contains("HP") || penaltyDescription.contains("damage")) {
            int damage = extractNumber(penaltyDescription);
            player.takeDamage(damage);
        } else if (penaltyDescription.contains("troop")) {
            if (!player.getTroops().isEmpty()) {
                player.removeTroop(player.getTroops().get(0));
            }
        } else if (penaltyDescription.contains("gold")) {
            int gold = extractNumber(penaltyDescription);
            player.spendGold(gold);
        }
    }
    
    private int extractNumber(String text) {
        String[] parts = text.split(" ");
        for (String part : parts) {
            if (part.matches("-?\\d+")) {
                return Math.abs(Integer.parseInt(part));
            }
        }
        return 1;
    }
}
