# Clash Royale Munchkin

A turn-based multiplayer card game that combines Clash Royale characters with Munchkin-style social mechanics. Built in Java as an OOP coursework project.

## How to Build and Run

### IntelliJ IDEA
1. **Open** the project: `File > Open` and select the `OOP_Game` folder.
2. **Mark sources root**: right-click `src/` > `Mark Directory as > Sources Root`.
3. **Run**: open `src/Main.java` and click the green play button, or use `Shift+F10`.

### Command Line
```bash
cd src
javac Main.java
java Main
```

The game runs in the terminal and requires 2-4 players.

## Game Mechanics

### Goal
Be the first player to reach **level 10**.

### Resources
| Resource | Starting | Per Turn | Usage |
|----------|----------|----------|-------|
| Level | 1 | -- | Win condition; adds to combat power. Never drops below 1 |
| Health | 20/20 | +2 regen | Reach 0 and you're eliminated -- the only way out of the game |
| Elixir | 10/10 | +3 regen | Spent to play cards |
| Gold | 0 | -- | Earned from battles; 10 gold buys 1 level |

### Turn Structure
1. **Regeneration** -- recover elixir and health.
2. **Draw** -- draw one card. A monster is fought immediately, anything else goes to your hand.
   Monsters are not dealt into the five opening cards; they are shuffled back into the deck.
3. **Actions** -- play cards, buy levels, or view status (repeat as desired).
4. **End Turn** -- if you hold more than 7 cards, choose which ones to discard.

A card you cannot pay for stays in your hand: elixir is checked before the card is spent.

### Card Types
- **Troops** (39 cards) -- persistent units that add to your combat power. Seven varieties from Skeleton (1 power) to P.E.K.K.A (8 power). A played troop stays on the table until a monster takes it.
- **Spells** (13 cards) -- Log and Fireball are kept until a battle and spent there for a power boost; Heal works immediately.
- **Monsters** (10 cards) -- fought the moment they are drawn. Goblin and Mega Knight are ground monsters, the Dragon flies.

62 cards in total. When the deck runs out, the discard pile is shuffled back in.

### Battle System
When a monster is drawn, a four-phase battle begins:
1. **Help** -- other players may join and add their power. They share the gold, and they share the penalty if the battle is lost.
2. **Spells** -- the battling player can spend spells for a power boost. Ground-only spells such as the Log cannot be used against a flying monster.
3. **Interference** -- opponents can spend spells to strengthen the monster. The same
   ground/air restriction applies here.
4. **Resolution** -- total player power vs. monster level decides the outcome.

Each monster carries its own penalty: the Goblin costs a level, the Dragon deals 5 damage, the Mega Knight destroys one of your troops.

## Project Structure

```
src/
├── Main.java                  # Entry point and player setup
├── cards/
│   ├── Card.java              # Abstract base class (polymorphism)
│   ├── MonsterCard.java       # Enemy cards that trigger battles
│   ├── SpellCard.java         # One-time effect cards
│   ├── TroopCard.java         # Persistent combat units
│   ├── monsters/              # Goblin, Dragon, MegaKnight
│   ├── spells/                # Fireball, Heal, Log
│   └── troops/                # Archer, Giant, GoblinBarrel, Knight,
│                              # PEKKA, Skeleton, Valkyrie
├── enums/
│   ├── CardRarity.java        # COMMON, RARE, EPIC, LEGENDARY
│   ├── PenaltyType.java       # LOSE_LEVEL, TAKE_DAMAGE, LOSE_TROOP
│   ├── SpellTargetType.java   # GROUND_ONLY, AIR_ONLY, BOTH
│   └── TroopType.java         # MELEE, RANGED, FLYING, BUILDING
├── game/
│   ├── Battle.java            # Multi-phase combat system
│   ├── Deck.java              # Card pool and discard management
│   └── Game.java              # Game loop and turn logic
└── player/
    └── Player.java            # Player state and resource management
```

## Technologies

- **Language:** Java 17+
- **Paradigm:** Object-Oriented Programming (inheritance, polymorphism, encapsulation, abstraction)
- **UI:** Console-based (Scanner for input, Unicode box-drawing for display)
- **Build:** No external dependencies -- standard JDK only
