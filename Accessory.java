interface Accessory {
  /**
   * Returns the display name of this accessory.
   *
   * requires: true
   * returns: the non-null name of this accessory
   * effects: none
   */
  String getName();

  /**
   * Returns the current enhancement level of this accessory.
   *
   * requires: true
   * returns: the current enhancement level (an integer >= 1)
   * effects: none
   */
  int getLevel();

  /**
   * Returns the weight of this accessory.
   *
   * requires: true
   * returns: the weight of this accessory (a value >= 0.0)
   * effects: none
   */
  double getWeight();

  /**
   * Returns the movement speed reduction imposed when this accessory is equipped.
   *
   * requires: true
   * returns: the speed decrease value (>= 0.0)
   * effects: none
   */
  double getSpeedDecrease();

  /**
   * Determines whether this accessory has class compatibility with the given
   * wearer.
   *
   * @param wearer the character to check compatibility against (may be null)
   *               requires: true
   *               returns: true if wearer is non-null and matches this
   *               accessory's compatible character type;
   *               false otherwise
   *               effects: none
   */
  boolean isCompatible(MurimCharacter wearer);

  /**
   * Enhances this accessory by increasing its level by one.
   *
   * requires: true
   * returns: nothing
   * effects: increments getLevel() of this accessory by 1
   */
  void levelUp();

  /**
   * Creates an independent copy of this accessory with identical attributes.
   *
   * requires: true
   * returns: a new Accessory instance of the same concrete type with equal
   * getName(),
   * getLevel(), getWeight(), getSpeedDecrease(), and combat scaling values
   * effects: none
   */
  Accessory copy();

  /**
   * Displays a formatted summary of this accessory's attributes.
   *
   * requires: true
   * returns: nothing
   * effects: prints this accessory's name, level, weight, and speed decrease to
   * standard output
   */
  void getDetail();
}

interface Weapon extends Accessory {
  /**
   * Returns the level-scaled base damage of this weapon.
   *
   * requires: true
   * returns: the effective base damage of this weapon at its current getLevel()
   * effects: none
   */
  double getBaseDamage();

  /**
   * Returns the additional synergy damage bonus granted to the specified wearer.
   *
   * @param wearer the character wielding this weapon (may be null)
   *               requires: true
   *               returns: the bonus damage granted to wearer if
   *               isCompatible(wearer) is true; 0.0 otherwise
   *               effects: none
   */
  double getDamageBonus(MurimCharacter wearer);
}

interface Defense extends Accessory {
  /**
   * Returns the level-scaled base defense of this defensive item.
   *
   * requires: true
   * returns: the effective base defense of this item at its current getLevel()
   * effects: none
   */
  double getBaseDefense();

  /**
   * Returns the additional synergy defense bonus granted to the specified wearer.
   *
   * @param wearer the character wearing this defensive item (may be null)
   *               requires: true
   *               returns: the bonus defense granted to wearer if
   *               isCompatible(wearer) is true; 0.0 otherwise
   *               effects: none
   */
  double getDefenseBonus(MurimCharacter wearer);
}

interface QiRelic extends Accessory {
  /**
   * Returns the Qi cost multiplier applied when the wearer uses Qi-consuming
   * abilities.
   *
   * @param wearer the character utilizing this relic (may be null)
   *               requires: true
   *               returns: a reduced multiplier in (0.0, 1.0) if
   *               isCompatible(wearer) is true; 1.0 otherwise
   *               effects: none
   */
  double getQiCost(MurimCharacter wearer);
}

abstract class AbstractAccessory implements Accessory {
  private final String name;
  private int level;
  private final double weight;
  private final double speedDecrease;

  /**
   * Constructs a base accessory with clamped non-negative attributes.
   *
   * @param name          the name of the accessory
   * @param level         the initial enhancement level
   * @param weight        the weight of the accessory
   * @param speedDecrease the speed penalty when equipped
   *                      requires: name != null && !name.isBlank()
   *                      returns: a new AbstractAccessory with getName() equal to
   *                      name,
   *                      getLevel() equal to max(1, level), getWeight() equal to
   *                      max(0.0, weight),
   *                      and getSpeedDecrease() equal to max(0.0, speedDecrease)
   *                      effects: none
   */
  public AbstractAccessory(String name, int level, double weight, double speedDecrease) {
    this.name = name;
    this.level = Math.max(1, level);
    this.weight = Math.max(0, weight);
    this.speedDecrease = Math.max(0, speedDecrease);
  }

  /**
   * Returns the name of this accessory.
   *
   * requires: true
   * returns: the name assigned to this accessory
   * effects: none
   */
  @Override
  public String getName() {
    return name;
  }

  /**
   * Returns the current enhancement level of this accessory.
   *
   * requires: true
   * returns: the current level (>= 1)
   * effects: none
   */
  @Override
  public int getLevel() {
    return level;
  }

  /**
   * Returns the weight of this accessory.
   *
   * requires: true
   * returns: the weight of this accessory (>= 0.0)
   * effects: none
   */
  @Override
  public double getWeight() {
    return weight;
  }

  /**
   * Returns the speed decrease imposed by this accessory.
   *
   * requires: true
   * returns: the speed decrease value (>= 0.0)
   * effects: none
   */
  @Override
  public double getSpeedDecrease() {
    return speedDecrease;
  }

  /**
   * Increases the enhancement level of this accessory by one.
   *
   * requires: true
   * returns: nothing
   * effects: increments getLevel() of this accessory by 1
   */
  @Override
  public void levelUp() {
    level++;
  }

  /**
   * Prints a formatted summary of this accessory to standard output.
   *
   * requires: true
   * returns: nothing
   * effects: prints "[<getName()>] => Lv.<getLevel()> , Weigth: <getWeight()> ,
   * Speed Decrease: <getSpeedDecrease()>"
   * followed by a newline to standard output
   */
  @Override
  public void getDetail() {
    IO.println(
        "[" + name + "] => Lv." + level + " , Weigth: " + weight + " , Speed Decrease: " + speedDecrease + "\\n");
  }
}

class SpiritSword extends AbstractAccessory implements Weapon {
  private final double baseDamage;

  /**
   * Constructs a SpiritSword weapon with clamped base damage.
   *
   * @param name          the name of the sword
   * @param level         the initial enhancement level
   * @param weight        the weight of the sword
   * @param speedDecrease the speed penalty when equipped
   * @param baseDamage    the raw base damage before level scaling
   *                      requires: name != null && !name.isBlank()
   *                      returns: a new SpiritSword initialized per
   *                      AbstractAccessory whose getBaseDamage()
   *                      at any level L = getLevel() equals max(1.0, baseDamage)
   *                      * (1 + 0.1 * L)
   *                      effects: none
   */
  public SpiritSword(String name, int level, double weight, double speedDecrease, double baseDamage) {
    super(name, level, weight, speedDecrease);
    this.baseDamage = Math.max(1, baseDamage);
  }

  /**
   * Checks whether the wearer is a SwordSaint.
   *
   * @param wearer the character to check compatibility against (may be null)
   *               requires: true
   *               returns: true if wearer is an instance of SwordSaint; false
   *               otherwise
   *               effects: none
   */
  @Override
  public boolean isCompatible(MurimCharacter wearer) {
    return wearer instanceof SwordSaint;
  }

  /**
   * Returns the level-scaled base damage of this sword.
   *
   * requires: true
   * returns: the sword's clamped initial base damage (>= 1.0) multiplied by (1 +
   * 0.1 * getLevel())
   * effects: none
   */
  @Override
  public double getBaseDamage() {
    return baseDamage * (1 + 0.1 * getLevel());
  }

  /**
   * Returns the synergy damage bonus for the given wearer.
   *
   * @param wearer the character wielding this sword (may be null)
   *               requires: true
   *               returns: getBaseDamage() if isCompatible(wearer) is true; 0.0
   *               otherwise
   *               effects: none
   */
  @Override
  public double getDamageBonus(MurimCharacter wearer) {
    return isCompatible(wearer) ? getBaseDamage() : 0;
  }

  /**
   * Creates an independent copy of this SpiritSword.
   *
   * requires: true
   * returns: a new SpiritSword instance with identical getName(), getLevel(),
   * getWeight(),
   * getSpeedDecrease(), and getBaseDamage() as this sword
   * effects: none
   */
  @Override
  public Accessory copy() {
    return new SpiritSword(getName(), getLevel(), getWeight(), getSpeedDecrease(), baseDamage);
  }
}

class Rune extends AbstractAccessory implements Defense, QiRelic {
  private final double baseDefense;

  /**
   * Constructs a Rune defensive Qi relic with clamped base defense.
   *
   * @param name          the name of the rune
   * @param level         the initial enhancement level
   * @param weight        the weight of the rune
   * @param speedDecrease the speed penalty when equipped
   * @param baseDefense   the raw base defense before level scaling
   *                      requires: name != null && !name.isBlank()
   *                      returns: a new Rune initialized per AbstractAccessory
   *                      whose getBaseDefense()
   *                      at any level L = getLevel() equals max(1.0, baseDefense)
   *                      * (1 + 0.05 * L)
   *                      effects: none
   */
  public Rune(String name, int level, double weight, double speedDecrease, double baseDefense) {
    super(name, level, weight, speedDecrease);
    this.baseDefense = Math.max(1, baseDefense);
  }

  /**
   * Checks whether the wearer is a Strategist.
   *
   * @param wearer the character to check compatibility against (may be null)
   *               requires: true
   *               returns: true if wearer is an instance of Strategist; false
   *               otherwise
   *               effects: none
   */
  @Override
  public boolean isCompatible(MurimCharacter wearer) {
    return wearer instanceof Strategist;
  }

  /**
   * Returns the level-scaled base defense of this rune.
   *
   * requires: true
   * returns: the rune's clamped initial base defense (>= 1.0) multiplied by (1 +
   * 0.05 * getLevel())
   * effects: none
   */
  @Override
  public double getBaseDefense() {
    return baseDefense * (1 + 0.05 * getLevel());
  }

  /**
   * Returns the synergy defense bonus for the given wearer.
   *
   * @param wearer the character wearing this rune (may be null)
   *               requires: true
   *               returns: 0.5 * getBaseDefense() if isCompatible(wearer) is
   *               true; 0.0 otherwise
   *               effects: none
   */
  @Override
  public double getDefenseBonus(MurimCharacter wearer) {
    return isCompatible(wearer) ? getBaseDefense() * 0.5 : 0;
  }

  /**
   * Returns the Qi cost multiplier for the given wearer.
   *
   * @param wearer the character using this rune (may be null)
   *               requires: true
   *               returns: 0.8 if isCompatible(wearer) is true; 1.0 otherwise
   *               effects: none
   */
  @Override
  public double getQiCost(MurimCharacter wearer) {
    return isCompatible(wearer) ? 0.8 : 1;
  }

  /**
   * Creates an independent copy of this Rune.
   *
   * requires: true
   * returns: a new Rune instance with identical getName(), getLevel(),
   * getWeight(),
   * getSpeedDecrease(), and getBaseDefense() as this rune
   * effects: none
   */
  @Override
  public Accessory copy() {
    return new Rune(getName(), getLevel(), getWeight(), getSpeedDecrease(), baseDefense);
  }
}

class Cauldron extends AbstractAccessory implements Defense, QiRelic {
  private final double baseDefense;

  /**
   * Constructs a Cauldron defensive Qi relic with clamped base defense.
   *
   * @param name          the name of the cauldron
   * @param level         the initial enhancement level
   * @param weight        the weight of the cauldron
   * @param speedDecrease the speed penalty when equipped
   * @param baseDefense   the raw base defense before level scaling
   *                      requires: name != null && !name.isBlank()
   *                      returns: a new Cauldron initialized per
   *                      AbstractAccessory whose getBaseDefense()
   *                      at any level L = getLevel() equals max(1.0, baseDefense)
   *                      * (1 + 0.05 * L)
   *                      effects: none
   */
  public Cauldron(String name, int level, double weight, double speedDecrease, double baseDefense) {
    super(name, level, weight, speedDecrease);
    this.baseDefense = Math.max(1, baseDefense);
  }

  /**
   * Checks whether the wearer is an Alchemist.
   *
   * @param wearer the character to check compatibility against (may be null)
   *               requires: true
   *               returns: true if wearer is an instance of Alchemist; false
   *               otherwise
   *               effects: none
   */
  @Override
  public boolean isCompatible(MurimCharacter wearer) {
    return wearer instanceof Alchemist;
  }

  /**
   * Returns the level-scaled base defense of this cauldron.
   *
   * requires: true
   * returns: the cauldron's clamped initial base defense (>= 1.0) multiplied by
   * (1 + 0.05 * getLevel())
   * effects: none
   */
  @Override
  public double getBaseDefense() {
    return baseDefense * (1 + 0.05 * getLevel());
  }

  /**
   * Returns the synergy defense bonus for the given wearer.
   *
   * @param wearer the character wearing this cauldron (may be null)
   *               requires: true
   *               returns: 0.3 * getBaseDefense() if isCompatible(wearer) is
   *               true; 0.0 otherwise
   *               effects: none
   */
  @Override
  public double getDefenseBonus(MurimCharacter wearer) {
    return isCompatible(wearer) ? getBaseDefense() * 0.3 : 0;
  }

  /**
   * Returns the Qi cost multiplier for the given wearer.
   *
   * @param wearer the character using this cauldron (may be null)
   *               requires: true
   *               returns: 0.5 if isCompatible(wearer) is true; 1.0 otherwise
   *               effects: none
   */
  @Override
  public double getQiCost(MurimCharacter wearer) {
    return isCompatible(wearer) ? 0.5 : 1;
  }

  /**
   * Creates an independent copy of this Cauldron.
   *
   * requires: true
   * returns: a new Cauldron instance with identical getName(), getLevel(),
   * getWeight(),
   * getSpeedDecrease(), and getBaseDefense() as this cauldron
   * effects: none
   */
  @Override
  public Accessory copy() {
    return new Cauldron(getName(), getLevel(), getWeight(), getSpeedDecrease(), baseDefense);
  }
}
