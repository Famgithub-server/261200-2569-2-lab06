/**
 * Represents the two hand equipment slots available to a MurimCharacter.
 */
enum HandSlot {
  LEFT, RIGHT
}

interface MurimCharacter {
  /**
   * Returns the display name of this character.
   *
   * requires: true
   * returns: the non-null name of this character
   * effects: none
   */
  String getName();

  /**
   * Returns the current cultivation stage of this character.
   *
   * requires: true
   * returns: the cultivation stage (an integer >= 1)
   * effects: none
   */
  int getCultivation();

  /**
   * Returns the innate talent multiplier of this character.
   *
   * requires: true
   * returns: the talent multiplier (a value >= 0.5)
   * effects: none
   */
  double getTalent();

  /**
   * Returns the current health points (HP) of this character.
   *
   * requires: true
   * returns: the current HP in [0.0, getMaxHP()]
   * effects: none
   */
  double getHP();

  /**
   * Returns the maximum health points (HP) of this character.
   *
   * requires: true
   * returns: the maximum HP determined by cultivation
   * effects: none
   */
  double getMaxHP();

  /**
   * Returns the current spiritual energy (Qi) of this character.
   *
   * requires: true
   * returns: the current Qi in [0.0, getMaxQi()]
   * effects: none
   */
  double getQi();

  /**
   * Returns the maximum spiritual energy (Qi) of this character.
   *
   * requires: true
   * returns: the maximum Qi determined by cultivation
   * effects: none
   */
  double getMaxQi();

  /**
   * Returns the effective movement speed of this character after equipment
   * penalties.
   *
   * requires: true
   * returns: the effective speed (a value >= 0.0)
   * effects: none
   */
  double getSpeed();

  /**
   * Returns the total weight of all currently equipped accessories.
   *
   * requires: true
   * returns: the combined weight of equipped accessories (>= 0.0)
   * effects: none
   */
  double getWeight();

  /**
   * Returns the maximum carrying weight capacity of this character.
   *
   * requires: true
   * returns: the maximum weight limit determined by cultivation
   * effects: none
   */
  double getMaxWeight();

  /**
   * Attempts to equip an independent copy of an accessory into the specified hand
   * slot.
   *
   * @param item the accessory to equip (may be null)
   * @param hand the target hand slot, LEFT or RIGHT (may be null)
   *             requires: true
   *             returns: true if item != null, hand != null, the specified hand
   *             slot is empty,
   *             and getWeight() + item.getWeight() <= getMaxWeight(); false
   *             otherwise
   *             effects: if conditions are met, equips a copy of item in the
   *             specified hand slot
   *             (updating getWeight() and getSpeed()) and prints a confirmation
   *             message to standard output;
   *             otherwise leaves equipment unchanged and prints a failure reason
   *             to standard output
   */
  boolean equipToHand(Accessory item, HandSlot hand);

  /**
   * Removes and returns the accessory equipped in the specified hand slot.
   *
   * @param hand the hand slot to unequip from, LEFT or RIGHT (may be null)
   *             requires: true
   *             returns: the Accessory previously equipped in the specified hand
   *             slot,
   *             or null if hand == null or that slot was already empty
   *             effects: if hand != null and the slot was occupied, empties that
   *             hand slot
   *             (updating getWeight() and getSpeed()) and prints an unequip
   *             message to standard output;
   *             if hand != null and the slot was empty, prints an empty-slot
   *             notice to standard output;
   *             if hand == null, produces no state change or output
   */
  Accessory unequip(HandSlot hand);

  /**
   * Meditates to recover Qi based on cultivation and talent if the character is
   * alive.
   *
   * requires: true
   * returns: nothing
   * effects: if getHP() > 0, increases getQi() (capped at getMaxQi()) and prints
   * the recovery status
   * to standard output; if getHP() <= 0, leaves getQi() unchanged and prints an
   * incapacitation message
   */
  void cultivateQi();

  /**
   * Applies incoming damage to this character after subtracting equipment defense
   * and temporary buffs.
   *
   * @param dmg the raw incoming damage amount
   *            requires: true
   *            returns: nothing
   *            effects: if getHP() <= 0, leaves state unchanged and prints a
   *            defeated notice to standard output;
   *            otherwise reduces getHP() by max(0.0, dmg - totalDefense) (clamped
   *            at 0.0),
   *            consumes any accumulated temporary defense buff, prints damage and
   *            HP details to standard output,
   *            and prints a fallen-in-battle announcement if getHP() reaches 0.0
   */
  void takeDamage(double dmg);

  /**
   * Advances this character's cultivation stage by one and fully restores HP and
   * Qi.
   *
   * requires: true
   * returns: nothing
   * effects: increments getCultivation() by 1, sets getHP() to the new
   * getMaxHP(),
   * sets getQi() to the new getMaxQi(), and prints a breakthrough announcement to
   * standard output
   */
  void cultivation();

  /**
   * Restores health points to this character if alive and the healing amount is
   * positive.
   *
   * @param amount the amount of HP to restore
   *               requires: true
   *               returns: nothing
   *               effects: if getHP() > 0 and amount > 0, increases getHP() by
   *               amount capped at getMaxHP();
   *               otherwise leaves state unchanged
   */
  void heal(double amount);

  /**
   * Adds a temporary defensive bonus that applies to the next incoming damage
   * instance.
   *
   * @param amount the amount of temporary defense to add
   *               requires: true
   *               returns: nothing
   *               effects: if amount > 0, increases this character's temporary
   *               defense buff by amount;
   *               otherwise leaves state unchanged
   */
  void addDefenseBuff(double amount);

  /**
   * Prints a detailed summary of this character's current attributes and equipped
   * items.
   *
   * requires: true
   * returns: nothing
   * effects: prints name, cultivation, talent, HP, Qi, speed, carrying weight,
   * and equipped hand items to standard output
   */
  void getDetail();
}

interface Combatant extends MurimCharacter {
  /**
   * Returns the effective physical attack damage of this combatant.
   *
   * requires: true
   * returns: the calculated physical attack damage
   * effects: none
   */
  double getDamage();

  /**
   * Performs a basic physical attack against the specified target.
   *
   * @param target the target character to attack (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target != null and getHP() > 0, prints an attack
   *               announcement to standard output
   *               and applies getDamage() damage to target; otherwise does
   *               nothing
   */
  void attack(MurimCharacter target);
}

interface Defender extends MurimCharacter {
  /**
   * Returns the effective base defense rating of this defender.
   *
   * requires: true
   * returns: the calculated base defense rating
   * effects: none
   */
  double getDefense();

  /**
   * Enters a defensive stance to gain a temporary defense buff.
   *
   * requires: true
   * returns: nothing
   * effects: if getHP() > 0, adds a defensive buff derived from getDefense() to
   * this character
   * and prints a stance message to standard output; otherwise does nothing
   */
  void activateGuard();
}

interface Alchemical extends MurimCharacter {
  /**
   * Brews and administers a healing elixir to restore the target's HP.
   *
   * @param target the character to heal (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target != null and this character is alive with
   *               sufficient Qi, deducts the Qi cost
   *               from getQi(), restores target's HP if target.getHP() > 0, and
   *               prints the healing summary
   *               to standard output; if target != null and this character is
   *               defeated or lacks Qi,
   *               prints a warning to standard output without healing
   */
  void brewElixir(MurimCharacter target);

  /**
   * Brews and throws poison to inflict damage onto the target.
   *
   * @param target the character to poison (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target != null and this character is alive with
   *               sufficient Qi, deducts the Qi cost
   *               from getQi(), prints a poison attack announcement, and inflicts
   *               poison damage onto target;
   *               if target != null and this character is defeated or lacks Qi,
   *               prints a warning without dealing damage
   */
  void brewPoison(MurimCharacter target);
}

interface SwordSaint extends Combatant {
  /**
   * Unleashes a Qi-infused Sword Aura strike against the target.
   *
   * @param target the character to attack (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target != null and this character is alive with
   *               sufficient Qi, deducts the Qi cost
   *               from getQi(), prints a Sword Aura announcement, and inflicts
   *               amplified damage onto target;
   *               if target != null and this character is defeated or lacks Qi,
   *               prints a warning without dealing damage
   */
  void swordAura(MurimCharacter target);

  /**
   * Returns the damage multiplier based on whether a weapon is currently
   * equipped.
   *
   * requires: true
   * returns: 1.0 if at least one Weapon is equipped; a penalty multiplier < 1.0
   * otherwise
   * effects: none
   */
  double getPenalty();
}

interface Alchemist extends Alchemical {
  /**
   * Conjures a Qi-powered cauldron shield to gain a temporary defense buff.
   *
   * requires: true
   * returns: nothing
   * effects: if this character is alive with sufficient Qi, deducts the Qi cost
   * from getQi(),
   * adds a defense buff to this character, and prints a shield activation
   * message;
   * otherwise prints a warning to standard output without modifying state
   */
  void cauldronShield();

  /**
   * Returns the herbal potency multiplier determined by talent and cultivation.
   *
   * requires: true
   * returns: the alchemical potency multiplier
   * effects: none
   */
  double getHerb();
}

interface Strategist extends Combatant, Defender {
  /**
   * Deploys an offensive formation to inflict heavy damage on the target.
   *
   * @param target the enemy character to attack (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target != null and this character is alive with
   *               sufficient Qi, deducts the Qi cost
   *               from getQi(), prints an offensive formation announcement, and
   *               inflicts formation damage onto target;
   *               if target != null and this character is defeated or lacks Qi,
   *               prints a warning without dealing damage
   */
  void offensiveFormation(MurimCharacter target);

  /**
   * Deploys a defensive formation to grant a temporary defense buff to an ally.
   *
   * @param ally the character to receive the defense buff (may be null)
   *             requires: true
   *             returns: nothing
   *             effects: if ally != null and this character is alive with
   *             sufficient Qi, deducts the Qi cost
   *             from getQi(), adds a defense buff to ally, and prints a defensive
   *             formation announcement;
   *             if ally != null and this character is defeated or lacks Qi,
   *             prints a warning without modifying state
   */
  void defensiveFormation(MurimCharacter ally);
}

abstract class AbstractMurimCharacter implements MurimCharacter {
  private final String name;
  private int cultivation;
  private final double talent;
  private final double baseSpeed;
  private double hp;
  private double qi;
  private double defenseBuff = 0;

  private Accessory leftHand;
  private Accessory rightHand;

  /**
   * Constructs a MurimCharacter with clamped initial stats and full HP and Qi.
   *
   * @param name        the name of the character
   * @param cultivation the initial cultivation stage
   * @param talent      the innate talent multiplier
   * @param baseSpeed   the base unencumbered movement speed
   *                    requires: name != null && !name.isBlank()
   *                    returns: a new AbstractMurimCharacter with getName() equal
   *                    to name,
   *                    getCultivation() equal to max(1, cultivation), getTalent()
   *                    equal to max(0.5, talent),
   *                    getHP() == getMaxHP(), getQi() == getMaxQi(), getWeight()
   *                    == 0.0,
   *                    and getSpeed() equal to max(1.0, baseSpeed) + 0.5 *
   *                    getCultivation()
   *                    effects: none
   */
  public AbstractMurimCharacter(String name, int cultivation, double talent, double baseSpeed) {
    this.name = name;
    this.cultivation = Math.max(1, cultivation);
    this.talent = Math.max(0.5, talent);
    this.baseSpeed = Math.max(1, baseSpeed);
    this.hp = getMaxHP();
    this.qi = getMaxQi();
  }

  /**
   * Returns the name of this character.
   *
   * requires: true
   * returns: the name assigned to this character
   * effects: none
   */
  @Override
  public String getName() {
    return name;
  }

  /**
   * Returns the current cultivation stage of this character.
   *
   * requires: true
   * returns: the current cultivation stage (>= 1)
   * effects: none
   */
  @Override
  public int getCultivation() {
    return cultivation;
  }

  /**
   * Returns the talent multiplier of this character.
   *
   * requires: true
   * returns: the talent multiplier (>= 0.5)
   * effects: none
   */
  @Override
  public double getTalent() {
    return talent;
  }

  /**
   * Returns the current health points of this character.
   *
   * requires: true
   * returns: the current HP in [0.0, getMaxHP()]
   * effects: none
   */
  @Override
  public double getHP() {
    return hp;
  }

  /**
   * Returns the maximum health points of this character.
   *
   * requires: true
   * returns: 100.0 + 25.0 * getCultivation()
   * effects: none
   */
  @Override
  public double getMaxHP() {
    return 100 + cultivation * 25;
  }

  /**
   * Returns the current spiritual energy (Qi) of this character.
   *
   * requires: true
   * returns: the current Qi in [0.0, getMaxQi()]
   * effects: none
   */
  @Override
  public double getQi() {
    return qi;
  }

  /**
   * Returns the maximum spiritual energy (Qi) of this character.
   *
   * requires: true
   * returns: 50.0 + 15.0 * getCultivation()
   * effects: none
   */
  @Override
  public double getMaxQi() {
    return 50 + cultivation * 15;
  }

  /**
   * Returns the maximum carrying weight capacity of this character.
   *
   * requires: true
   * returns: 15.0 + 3.0 * getCultivation()
   * effects: none
   */
  @Override
  public double getMaxWeight() {
    return 15 + cultivation * 3;
  }

  /**
   * Returns the combined weight of all currently equipped accessories.
   *
   * requires: true
   * returns: the sum of getWeight() for all equipped accessories (0.0 if none
   * equipped)
   * effects: none
   */
  @Override
  public double getWeight() {
    double total = 0;

    if (leftHand != null)
      total += leftHand.getWeight();
    if (rightHand != null)
      total += rightHand.getWeight();

    return total;
  }

  /**
   * Returns the effective movement speed after cultivation bonus and equipment
   * speed penalties.
   *
   * requires: true
   * returns: max(0.0, baseSpeed + 0.5 * getCultivation() -
   * totalEquippedSpeedDecrease)
   * effects: none
   */
  @Override
  public double getSpeed() {
    double speedPenalty = 0;

    if (leftHand != null)
      speedPenalty += leftHand.getSpeedDecrease();
    if (rightHand != null)
      speedPenalty += rightHand.getSpeedDecrease();

    return Math.max(0, baseSpeed + cultivation * 0.5 - speedPenalty);
  }

  /**
   * Attempts to equip an independent copy of an accessory into the specified hand
   * slot.
   *
   * @param item the accessory to equip (may be null)
   * @param hand the target hand slot, LEFT or RIGHT (may be null)
   *             requires: true
   *             returns: true if item != null, hand != null, the specified hand
   *             slot is empty,
   *             and getWeight() + item.getWeight() <= getMaxWeight(); false
   *             otherwise
   *             effects: if conditions are met, places a copy of item in the
   *             specified hand slot
   *             (updating getWeight() and getSpeed()) and prints an equipment
   *             confirmation message;
   *             otherwise leaves equipped items unchanged and prints a failure
   *             reason to standard output
   */
  @Override
  public boolean equipToHand(Accessory item, HandSlot hand) {
    if (item == null || hand == null) {
      IO.println("[" + name + "] Invalid item or hand slot");
      return false;
    }
    if (hand == HandSlot.LEFT && leftHand != null) {
      IO.println("[" + name + "] " + "left hand is already occupied");
      return false;
    }
    if (hand == HandSlot.RIGHT && rightHand != null) {
      IO.println("[" + name + "] " + "right hand is already occupied");
      return false;
    }
    if (getWeight() + item.getWeight() > getMaxWeight()) {
      IO.println("[" + name + "] Weight limit exceeded! \\n-> Cannot equip " + item.getName());
      return false;
    }

    Accessory Item = item.copy();
    if (hand == HandSlot.LEFT) {
      leftHand = Item;
    } else {
      rightHand = Item;
    }

    IO.println("[" + name + "] Equipped " + item.getName() + " (Lv." + item.getLevel() + ") in " + hand
        + " hand | Synergy: " + item.isCompatible(this));
    return true;
  }

  /**
   * Removes and returns the accessory held in the specified hand slot.
   *
   * @param hand the hand slot to unequip from, LEFT or RIGHT (may be null)
   *             requires: true
   *             returns: the Accessory previously equipped in the specified hand
   *             slot,
   *             or null if hand == null or that slot was empty
   *             effects: if hand != null and the slot was occupied, clears that
   *             hand slot
   *             (updating getWeight() and getSpeed()) and prints an unequip
   *             confirmation to standard output;
   *             if hand != null and the slot was empty, prints an empty-slot
   *             notice to standard output;
   *             if hand == null, produces no state change or output
   */
  @Override
  public Accessory unequip(HandSlot hand) {
    if (hand == null)
      return null;

    Accessory item = hand == HandSlot.LEFT ? leftHand : rightHand;

    if (hand == HandSlot.LEFT) {
      leftHand = null;
    } else {
      rightHand = null;
    }

    if (item != null) {
      IO.println("[" + name + "] Unequipped " + item.getName() + " from " + hand + " hand");
    } else {
      IO.println("[" + name + "] " + hand + " hand is already empty");
    }
    return item;
  }

  /**
   * Recovers spiritual energy (Qi) through meditation if this character is alive.
   *
   * requires: true
   * returns: nothing
   * effects: if getHP() > 0, increases getQi() by (15.0 + 3.0 * getCultivation())
   * * getTalent()
   * (capped at getMaxQi()) and prints the Qi recovery status to standard output;
   * if getHP() <= 0, leaves getQi() unchanged and prints an incapacitation notice
   */
  @Override
  public void cultivateQi() {
    if (hp <= 0) {
      IO.println("[" + name + "] Cannot cultivate Qi while incapacitated");
      return;
    }

    double recoveredQi = (15 + cultivation * 3) * talent;
    qi = Math.min(getMaxQi(), qi + recoveredQi);
    IO.println(String.format("[%s] Cultivated Qi +%.1f (Current Qi: %.1f/%.1f)",
        name, recoveredQi, qi, getMaxQi()));
  }

  /**
   * Advances cultivation to the next stage and fully restores HP and Qi.
   *
   * requires: true
   * returns: nothing
   * effects: increments getCultivation() by 1, sets getHP() to the updated
   * getMaxHP(),
   * sets getQi() to the updated getMaxQi(), and prints a breakthrough message to
   * standard output
   */
  @Override
  public void cultivation() {
    cultivation++;
    hp = getMaxHP();
    qi = getMaxQi();
    IO.println("[" + name + "] Breakthrough! Cultivation reached Stage " + cultivation);
  }

  /**
   * Restores health points to this character if alive and the healing amount is
   * positive.
   *
   * @param amount the amount of health points to restore
   *               requires: true
   *               returns: nothing
   *               effects: if getHP() > 0 and amount > 0, increases getHP() by
   *               amount capped at getMaxHP();
   *               otherwise leaves state unchanged
   */
  @Override
  public void heal(double amount) {
    if (hp > 0 && amount > 0) {
      hp = Math.min(getMaxHP(), hp + amount);
    }
  }

  /**
   * Adds temporary defensive protection to this character.
   *
   * @param amount the amount of defense bonus to add
   *               requires: true
   *               returns: nothing
   *               effects: if amount > 0, adds amount to this character's
   *               accumulated temporary defense buff;
   *               otherwise leaves state unchanged
   */
  @Override
  public void addDefenseBuff(double amount) {
    if (amount > 0) {
      defenseBuff += amount;
    }
  }

  /**
   * Processes incoming damage, mitigating it with equipment defense and temporary
   * defense buffs.
   *
   * @param dmg the incoming raw damage amount
   *            requires: true
   *            returns: nothing
   *            effects: if getHP() <= 0, leaves state unchanged and prints an
   *            already-defeated message;
   *            otherwise reduces getHP() by max(0.0, dmg - (equippedDefense +
   *            temporaryDefenseBuff))
   *            clamped at 0.0, resets temporaryDefenseBuff to 0.0, prints damage
   *            and HP details
   *            to standard output, and prints a defeat announcement if getHP()
   *            becomes 0.0
   */
  @Override
  public void takeDamage(double dmg) {
    if (hp <= 0) {
      IO.println("   -> [" + name + "] is already defeated.");
      return;
    }

    double totalDefense = getGearDefense() + defenseBuff;
    double damage = Math.max(0, dmg - totalDefense);

    hp = Math.max(0, hp - damage);
    defenseBuff = 0;

    IO.println(String.format("   -> [%s] took %.1f damage (Blocked %.1f) | HP: %.1f/%.1f (%.1f%%)\\n", name, damage,
        totalDefense,
        hp, getMaxHP(), 100 * hp / getMaxHP()));

    if (hp == 0) {
      IO.println("   *** [" + name + "] has fallen in battle! ***");
    }
  }

  /**
   * Attempts to consume Qi for an ability, applying cost multipliers from any
   * equipped QiRelics.
   *
   * @param baseCost the base Qi cost before relic multipliers
   *                 requires: true
   *                 returns: true if getHP() > 0 and getQi() >= finalCost (where
   *                 finalCost is baseCost multiplied
   *                 by getQiCost(this) of every equipped QiRelic); false
   *                 otherwise
   *                 effects: if getHP() <= 0, prints a defeated warning without
   *                 modifying getQi();
   *                 else if getQi() < finalCost, prints an insufficient-Qi
   *                 warning without modifying getQi();
   *                 else deducts finalCost from getQi()
   */
  protected boolean consumeQi(double baseCost) {
    if (hp <= 0) {
      IO.println("[" + name + "] Cannot act while defeated.");
      return false;
    }

    double multiplier = 1;
    for (Accessory item : new Accessory[] { leftHand, rightHand }) {
      if (item instanceof QiRelic relic) {
        multiplier *= relic.getQiCost(this);
      }
    }

    double finalCost = baseCost * multiplier;
    if (qi < finalCost) {
      IO.println(String.format("[%s] Insufficient Qi! (Required: %.1f, Available: %.1f)",
          name, finalCost, qi));
      return false;
    }

    qi -= finalCost;
    return true;
  }

  /**
   * Computes total weapon damage contributed by all equipped Weapon accessories.
   *
   * requires: true
   * returns: the sum of (weapon.getBaseDamage() + weapon.getDamageBonus(this))
   * across all equipped Weapon items (0.0 if none equipped)
   * effects: none
   */
  protected double getGearDamage() {
    double totalDamage = 0;

    for (Accessory item : new Accessory[] { leftHand, rightHand }) {
      if (item instanceof Weapon weapon) {
        totalDamage += weapon.getBaseDamage() + weapon.getDamageBonus(this);
      }
    }
    return totalDamage;
  }

  /**
   * Computes total defense contributed by all equipped Defense accessories.
   *
   * requires: true
   * returns: the sum of (defense.getBaseDefense() +
   * defense.getDefenseBonus(this))
   * across all equipped Defense items (0.0 if none equipped)
   * effects: none
   */
  protected double getGearDefense() {
    double totalDefense = 0;

    for (Accessory item : new Accessory[] { leftHand, rightHand }) {
      if (item instanceof Defense defense) {
        totalDefense += defense.getBaseDefense() + defense.getDefenseBonus(this);
      }
    }
    return totalDefense;
  }

  /**
   * Checks whether at least one Weapon is currently equipped in either hand.
   *
   * requires: true
   * returns: true if either equipped slot holds a Weapon instance; false
   * otherwise
   * effects: none
   */
  protected boolean hasWeaponEquipped() {
    return (leftHand instanceof Weapon) || (rightHand instanceof Weapon);
  }

  /**
   * Prints the full status sheet and equipped accessory details of this
   * character.
   *
   * requires: true
   * returns: nothing
   * effects: prints formatted character stats and equipped item details to
   * standard output
   */
  @Override
  public void getDetail() {
    IO.println(String.format(
        "===============================\\n%s (Cultivation: %d)\\n Talent: %.1f\\n HP: %.1f / %.1f (%.1f%%)\\n Qi: %.1f / %.1f (%.1f%%)\\n Speed: %.1f\\n Weight: %.1f / %.1f (%.1f%%)\\n",
        name,
        getCultivation(), getTalent(),
        hp, getMaxHP(), (hp / getMaxHP()) * 100,
        qi, getMaxQi(), (qi / getMaxQi()) * 100,
        getSpeed(),
        getWeight(), getMaxWeight(), (getWeight() / getMaxWeight()) * 100));
    getAccDetail();
  }

  /**
   * Prints the name, level, and weight of each currently equipped hand accessory.
   *
   * requires: true
   * returns: nothing
   * effects: prints details of any occupied left or right hand equipment to
   * standard output
   */
  protected void getAccDetail() {
    if (leftHand != null)
      IO.println("\\nLeft hand -> " + leftHand.getName() + " (Lv." + leftHand.getLevel() + ") \\nWeight: "
          + leftHand.getWeight() + "kg");
    if (rightHand != null)
      IO.println("\\nRight hand -> " + rightHand.getName() + " (Lv." + rightHand.getLevel() + ") \\nWeight: "
          + rightHand.getWeight() + "kg");
  }
}
