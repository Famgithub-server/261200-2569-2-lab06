class SectSwordSaint extends AbstractMurimCharacter implements SwordSaint {
  /**
   * Constructs a SectSwordSaint with a base speed of 12.0.
   *
   * @param name        the name of the Sword Saint
   * @param cultivation the initial cultivation stage
   * @param talent      the innate talent multiplier
   *                    requires: name != null && !name.isBlank()
   *                    returns: a new SectSwordSaint initialized per
   *                    AbstractMurimCharacter with base speed 12.0
   *                    effects: none
   */
  public SectSwordSaint(String name, int cultivation, double talent) {
    super(name, cultivation, talent, 12);
  }

  /**
   * Returns the damage multiplier based on whether a weapon is equipped.
   *
   * requires: true
   * returns: 1.0 if at least one Weapon is equipped; 0.7 otherwise
   * effects: none
   */
  @Override
  public double getPenalty() {
    return hasWeaponEquipped() ? 1 : 0.7;
  }

  /**
   * Returns the effective physical attack damage of this Sword Saint.
   *
   * requires: true
   * returns: (15.0 + 4.0 * getCultivation() + equippedWeaponDamage) *
   * getPenalty()
   * effects: none
   */
  @Override
  public double getDamage() {
    double base = 15 + getCultivation() * 4;
    return (base + getGearDamage()) * getPenalty();
  }

  /**
   * Strikes the target with swordsmanship if both characters are valid and this
   * character is alive.
   *
   * @param target the target character to attack (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target != null and getHP() > 0, prints an attack
   *               announcement with the penalty
   *               multiplier to standard output and inflicts getDamage() damage
   *               onto target;
   *               otherwise does nothing
   */
  @Override
  public void attack(MurimCharacter target) {
    if (target == null || getHP() <= 0)
      return;

    IO.println(String.format("[%s] Strikes %s with swordsmanship! (Penalty multiplier: %.2fx)",
        getName(), target.getName(), getPenalty()));
    target.takeDamage(getDamage());
  }

  /**
   * Unleashes a Qi-consuming Sword Aura strike dealing 1.6x attack damage to the
   * target.
   *
   * @param target the target character to attack (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target == null, does nothing;
   *               else if this character is defeated (getHP() <= 0) or lacks the
   *               effective Qi cost of 20.0,
   *               prints a warning to standard output without modifying state;
   *               else deducts the effective Qi cost from getQi(), prints a Sword
   *               Aura announcement,
   *               and inflicts 1.6 * getDamage() damage onto target
   */
  @Override
  public void swordAura(MurimCharacter target) {
    if (target == null || !consumeQi(20))
      return;

    double auraDamage = getDamage() * 1.6;
    IO.println(String.format("[%s] Unleashes 'Sword Aura' at %s! (Remaining Qi: %.1f)",
        getName(), target.getName(), getQi()));
    target.takeDamage(auraDamage);
  }
}

class SectAlchemist extends AbstractMurimCharacter implements Alchemist {
  /**
   * Constructs a SectAlchemist with a base speed of 10.0.
   *
   * @param name        the name of the Alchemist
   * @param cultivation the initial cultivation stage
   * @param talent      the innate talent multiplier
   *                    requires: name != null && !name.isBlank()
   *                    returns: a new SectAlchemist initialized per
   *                    AbstractMurimCharacter with base speed 10.0
   *                    effects: none
   */
  public SectAlchemist(String name, int cultivation, double talent) {
    super(name, cultivation, talent, 10);
  }

  /**
   * Returns the herbal potency multiplier of this Alchemist.
   *
   * requires: true
   * returns: 1.0 + 0.5 * getTalent() + 0.05 * getCultivation()
   * effects: none
   */
  @Override
  public double getHerb() {
    return 1 + (getTalent()) * 0.5 + getCultivation() * 0.05;
  }

  /**
   * Brews a healing elixir to restore HP to the target character.
   *
   * @param target the character to heal (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target == null, does nothing;
   *               else if this character is defeated (getHP() <= 0) or lacks the
   *               effective Qi cost of 18.0,
   *               prints a warning to standard output without modifying state;
   *               else deducts the effective Qi cost from getQi(), heals target
   *               by
   *               (25.0 + 5.0 * getCultivation()) * getHerb() (if target.getHP()
   *               > 0, capped at target.getMaxHP()),
   *               and prints the healing summary and target HP status to standard
   *               output
   */
  @Override
  public void brewElixir(MurimCharacter target) {
    if (target == null || !consumeQi(18))
      return;

    double healAmount = (25 + getCultivation() * 5) * getHerb();
    target.heal(healAmount);

    IO.println(String.format("[%s] Brewed 'Elixir' for %s (+%.1f HP) | Remaining Qi: %.1f",
        getName(), target.getName(), healAmount, getQi()));
    IO.print("   +> [" + target.getName() + "] ");
    IO.println(String.format(" | HP: %.1f/%.1f (%.1f%%)", target.getHP(), target.getMaxHP(),
        100 * target.getHP() / target.getMaxHP()));
  }

  /**
   * Brews and throws poison to damage the target character.
   *
   * @param target the character to poison (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target == null, does nothing;
   *               else if this character is defeated (getHP() <= 0) or lacks the
   *               effective Qi cost of 16.0,
   *               prints a warning to standard output without modifying state;
   *               else deducts the effective Qi cost from getQi(), prints a
   *               poison announcement,
   *               and inflicts (20.0 + 4.0 * getCultivation()) * getHerb() damage
   *               onto target
   */
  @Override
  public void brewPoison(MurimCharacter target) {
    if (target == null || !consumeQi(16))
      return;

    double poisonDamage = (20 + getCultivation() * 4) * getHerb();

    IO.println(String.format("[%s] Throws 'Ten-Thousand Blossom Poison' at %s! | Remaining Qi: %.1f", getName(),
        target.getName(), getQi()));
    target.takeDamage(poisonDamage);
  }

  /**
   * Summons a Mystic Cauldron Guard to grant this Alchemist a temporary defense
   * buff.
   *
   * requires: true
   * returns: nothing
   * effects: if this character is defeated (getHP() <= 0) or lacks the effective
   * Qi cost of 12.0,
   * prints a warning to standard output without modifying state;
   * else deducts the effective Qi cost from getQi(), adds 20.0 + 1.2 *
   * equippedDefense
   * to this character's temporary defense buff, and prints a shield activation
   * message
   */
  @Override
  public void cauldronShield() {
    if (!consumeQi(12))
      return;

    double shieldValue = 20 + getGearDefense() * 1.2;
    addDefenseBuff(shieldValue);

    IO.println(String.format("[%s] Summons 'Mystic Cauldron Guard' (+%.1f Defense) | Remaining Qi: %.1f",
        getName(), shieldValue, getQi()));
  }
}

class SectStrategist extends AbstractMurimCharacter implements Strategist {
  /**
   * Constructs a SectStrategist with a base speed of 11.0.
   *
   * @param name        the name of the Strategist
   * @param cultivation the initial cultivation stage
   * @param talent      the innate talent multiplier
   *                    requires: name != null && !name.isBlank()
   *                    returns: a new SectStrategist initialized per
   *                    AbstractMurimCharacter with base speed 11.0
   *                    effects: none
   */
  public SectStrategist(String name, int cultivation, double talent) {
    super(name, cultivation, talent, 11);
  }

  /**
   * Returns the effective tactical attack damage of this Strategist.
   *
   * requires: true
   * returns: 10.0 + 3.0 * getCultivation() + equippedWeaponDamage
   * effects: none
   */
  @Override
  public double getDamage() {
    return 10 + getCultivation() * 3 + getGearDamage();
  }

  /**
   * Returns the effective base defense rating of this Strategist.
   *
   * requires: true
   * returns: 12.0 + 3.0 * getCultivation() + equippedDefense
   * effects: none
   */
  @Override
  public double getDefense() {
    return 12 + getCultivation() * 3 + getGearDefense();
  }

  /**
   * Executes a basic tactical strike against the target if alive and target is
   * non-null.
   *
   * @param target the target character to attack (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target != null and getHP() > 0, prints a tactical
   *               strike announcement
   *               to standard output and inflicts getDamage() damage onto target;
   *               otherwise does nothing
   */
  @Override
  public void attack(MurimCharacter target) {
    if (target == null || getHP() <= 0)
      return;

    IO.println("[" + getName() + "] Executes a tactical strike against " + target.getName() + "!");
    target.takeDamage(getDamage());
  }

  /**
   * Enters a defensive stance to gain a temporary defense buff if alive.
   *
   * requires: true
   * returns: nothing
   * effects: if getHP() > 0, adds 0.8 * getDefense() to this character's
   * temporary defense buff
   * and prints a defensive stance message to standard output; otherwise does
   * nothing
   */
  @Override
  public void activateGuard() {
    if (getHP() <= 0)
      return;

    double guardBonus = getDefense() * 0.8;
    addDefenseBuff(guardBonus);
    IO.println(String.format("[%s] Enters defensive stance (+%.1f Defense)", getName(), guardBonus));
  }

  /**
   * Deploys an offensive formation to inflict amplified damage onto the target.
   *
   * @param target the enemy character to attack (may be null)
   *               requires: true
   *               returns: nothing
   *               effects: if target == null, does nothing;
   *               else if this character is defeated (getHP() <= 0) or lacks the
   *               effective Qi cost of 24.0,
   *               prints a warning to standard output without modifying state;
   *               else deducts the effective Qi cost from getQi(), prints a
   *               formation announcement,
   *               and inflicts 1.5 * getDamage() + 10.0 * getTalent() damage onto
   *               target
   */
  @Override
  public void offensiveFormation(MurimCharacter target) {
    if (target == null || !consumeQi(24))
      return;

    double formationDamage = getDamage() * 1.5 + getTalent() * 10;
    IO.println(String.format("[%s] Deploys 'Eight Trigrams Slaughter Formation' on %s! | Remaining Qi: %.1f",
        getName(), target.getName(), getQi()));
    target.takeDamage(formationDamage);
  }

  /**
   * Deploys a defensive formation to grant an ally a temporary defense buff.
   *
   * @param ally the character to receive the defense buff (may be null)
   *             requires: true
   *             returns: nothing
   *             effects: if ally == null, does nothing;
   *             else if this character is defeated (getHP() <= 0) or lacks the
   *             effective Qi cost of 18.0,
   *             prints a warning to standard output without modifying state;
   *             else deducts the effective Qi cost from getQi(), adds 1.1 *
   *             getDefense()
   *             to ally's temporary defense buff, and prints a formation
   *             announcement to standard output
   */
  @Override
  public void defensiveFormation(MurimCharacter ally) {
    if (ally == null || !consumeQi(18))
      return;

    double buffAmount = getDefense() * 1.1;
    ally.addDefenseBuff(buffAmount);
    IO.println(String.format("[%s] Deploys 'Celestial Shield Formation' for %s (+%.1f Defense) | Remaining Qi: %.1f",
        getName(), ally.getName(), buffAmount, getQi()));
  }
}
