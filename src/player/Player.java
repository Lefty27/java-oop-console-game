package player;

import cards.Card;
import cards.TroopCard;
import cards.SpellCard;
import java.util.ArrayList;
import java.util.List;

// Represents a player in the card game by applying incapsulation principles(OOP)
public class Player {
    private String name;
    private int level;
    private int health;
    private int maxHealth;
    private int gold;
    private int elixir;
    private int maxElixir;

    private List<Card> hand;
    private List<TroopCard> troops;
    private List<SpellCard> spells;

    private boolean isAlive;

    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.health = 20;
        this.maxHealth = 20;
        this.gold = 0;
        this.elixir = 10;
        this.maxElixir = 10;

        this.hand = new ArrayList<>();
        this.troops = new ArrayList<>();
        this.spells = new ArrayList<>();

        this.isAlive = true;
    }

    //getters

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getGold() {
        return gold;
    }

    public int getElixir() {
        return elixir;
    }

    public int getMaxElixir() {
        return maxElixir;
    }

    public List<Card> getHand() {
        return new ArrayList<>(hand);
    }

    public List<TroopCard> getTroops() {
        return new ArrayList<>(troops);
    }

    public List<SpellCard> getSpells() {
        return new ArrayList<>(spells);
    }

    public boolean isAlive() {
        return isAlive;
    }

    // managing the level


    public void addLevel(int amount) {
        level += amount;
        System.out.println(name + "gains " + amount + " level points! New level: " + level);

        if (level >= 10) {
            System.out.println(name + " has reached level 10 and wins the game!");
        }
    }

    public void loseLevel(int amount) {
        level -= amount;
        System.out.println(name + "loses " + amount + " level points! New level: " + level);

        if (level <= 0) {
            level = 0;
            isAlive = false;
            System.out.println(name + " has reached level 0 and is out of the game!");
        }
    }
    
    // managing health
    public void heal(int amount) {
        health = Math.min(health + amount, maxHealth);
        System.out.println(name + " heals " + amount + " health points! Current health: " + health + "/" + maxHealth);
    }

    public void takeDamage(int amount) {
        health -= amount;
        System.out.println(name + " takes " + amount + " damage! Current health: " + health + "/" + maxHealth);

        if (health <= 0) {
            health = 0;
            isAlive = false;
            System.out.println(name + " is dead!");
        }
    }

    public void increaseMaxHealth(int amount) {
        maxHealth += amount;
        health += amount;
        health += amount;
        System.out.println(name + "'s max health increases by " + amount + "! New max health: " + maxHealth);
    }

    // managing gold

    public void addGold(int amount) {
        gold += amount;
        System.out.println(name + " gains " + amount + " gold! Current gold: " + gold);
    }

    public boolean spendGold(int amount) {
        if (gold >= amount) {
            gold -= amount;
            System.out.println(name + " spends " + amount + " gold! Current gold: " + gold);
            return true;
        } else {
            System.out.println(name + " does not have enough gold to spend " + amount + " gold! Current gold: " + gold);
            return false;
        }
    }

    // managing elixir

    public void addElixir(int amount) {
        elixir = Math.min(elixir + amount, maxElixir);
    }

    public boolean spendElixir(int amount) {
        if (elixir >= amount) {
            elixir -= amount;
            return true;
        }
        return false;
    }

    public void increaseMaxElixir(int amount) {
        maxElixir += amount;
        System.out.println(name + "'s max elixir increases by " + amount + "! New max elixir: " + maxElixir);
    }

    // managing cards in hand

    public void drawCard(Card card) {
        hand.add(card);
    }

    public void removeCard(Card card) {
        hand.remove(card);
    }

    public void addTroop(TroopCard troop) {
        troops.add(troop);
        System.out.println(name + "receives a troop card: " + troop.getName() + ".");
    }

    public void removeTroop(TroopCard troop) {
        troops.remove(troop);
        System.out.println(name + "loses a troop card: " + troop.getName() + ".");
    }

    public void addSpell(SpellCard spell) {
        spells.add(spell);
        System.out.println(name + "receives a spell card: " + spell.getName() + ".");
    }

    public void removeSpell(SpellCard spell) {
        spells.remove(spell);
        System.out.println(name + "loses a spell card: " + spell.getName() + ".");
    }

    // power calculation

    public int calcTotalPower() {
        int totalPower = level;

        for (TroopCard troop : troops) {
            totalPower += troop.getPower();
        }

        return totalPower;
    }

    //info display

    public void displayStatus() {
        System.out.println("\n================================");
        System.out.println("Player: " + name);
        System.out.println("=================================");
        System.out.println("Level: " + level + " " + "⭐".repeat(Math.min(level, 10)));
        System.out.println("Health: " + health + "/" + maxHealth + " ❤ ");
        System.out.println("Gold: " + gold + " 💰 ");
        System.out.println("Elixir: " + elixir + "/" + maxElixir + " 🔮 ");
        System.out.println();

        System.out.println("Troops (" + troops.size() + "): ");
        if(troops.isEmpty()){
            System.out.println("  None");
        } else {
            for (TroopCard troop : troops) {
                System.out.println(" " + troop.getType().getEmoji() + " " + troop.getName() + " (Power: " + troop.getPower() + ")");
            }
        }
        System.out.println();

        System.out.println("Spells (" + spells.size() + "): ");
        if(spells.isEmpty()){
            System.out.println(" None");
        } else {
            for (SpellCard spell : spells) {
                System.out.println(" ✨ " + spell.getName());
            }
        }
        System.out.println("=================================\n");

        System.out.println("Hand Size: " + hand.size() + " cards");
        if (hand.isEmpty()) {
            System.out.println(" (no cards in hand)");
        } else {
            for (int i = 0; i < hand.size(); i++) {
                System.out.println(" " + (i + 1) + ". " + hand.get(i).getInfo());
            }
        }

        System.out.println("\nTotal Power: " + calcTotalPower() + " ⚔️");
        System.out.println("=================================\n");
    }

    @Override
    public String toString() {
        return name + " (Level: " + level + ", Health: " + health + "/" + maxHealth + ", Gold: " + gold + ", Elixir: " + elixir + "/" + maxElixir + ")";
    }
}
