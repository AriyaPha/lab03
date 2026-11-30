class RPGCharacter {
    private String name;
    private int level;
    private double currentHP;
    private double currentMana;
    private double baseRunSpeed;

    private Sword equippedSword;
    private Shield equippedShield;

    RPGCharacter(String name, double baseRunSpeed) {
        this.name = name;
        this.level = 1;
        this.baseRunSpeed = baseRunSpeed;
        this.currentHP = getMaxHP();
        this.currentMana = getMaxMana();
    }

    double getMaxHP() {
        return 100.0 + 10.0 * level;
    }

    double getMaxMana() {
        return 50.0 + 2.0 * level;
    }

    double getMaxRunSpeed() {
        return baseRunSpeed * (1 + 0.03 * level);
    }

    double getCurrentRunSpeed() {
        double speed = getMaxRunSpeed();
        if (equippedSword != null) {
            speed -= equippedSword.getRunSpeedDecrease(baseRunSpeed);
        }
        if (equippedShield != null) {
            speed -= equippedShield.getRunSpeedDecrease(baseRunSpeed);
        }
        if (speed < 0) {
            speed = 0;
        }
        return speed;
    }

    void levelUp() {
        this.level++;
        this.currentHP = getMaxHP();
        this.currentMana = getMaxMana();
    }

    void equipSword(Sword sword) {
        this.equippedSword = sword;
    }

    void unequipSword() {
        this.equippedSword = null;
    }

    void equipShield(Shield shield) {
        this.equippedShield = shield;
    }

    void unequipShield() {
        this.equippedShield = null;
    }

    void attack(RPGCharacter target) {
        if (this.equippedSword == null) {
            System.out.println(this.name + " has no sword equipped!");
            return;
        }

        double rawDamage = this.equippedSword.getDamage();
        double defense = 0.0;
        if (target.equippedShield != null) {
            defense = target.equippedShield.getDefense();
        }
        double actualDamage = rawDamage - defense;
        if (actualDamage < 0) {
            actualDamage = 0;
        }

        target.currentHP = target.currentHP - actualDamage;
        if (target.currentHP < 0) {
            target.currentHP = 0;
        }
        System.out.println(this.name + " attacks " + target.name + " for " + String.format("%.2f", actualDamage) + " damage! (" + target.name + " HP: " + String.format("%.2f", target.currentHP) + "/" + String.format("%.2f", target.getMaxHP()) + ")");
    }

    void printStatus() {
        System.out.println("=== " + name + " (Lv." + level + ") ===");
        System.out.printf("HP: %.2f / %.2f%n", currentHP, getMaxHP());
        System.out.printf("Mana: %.2f / %.2f%n", currentMana, getMaxMana());
        System.out.printf("Run Speed: %.2f (Max: %.2f)%n", getCurrentRunSpeed(), getMaxRunSpeed());

        if (equippedSword != null) {
            System.out.printf("Sword (Lv.%d): %.2f Damage%n", equippedSword.getLevel(), equippedSword.getDamage());
        } else {
            System.out.println("Sword (None): 0.00 Damage");
        }

        if (equippedShield != null) {
            System.out.printf("Shield (Lv.%d): %.2f Defense%n", equippedShield.getLevel(), equippedShield.getDefense());
        } else {
            System.out.println("Shield (None):  0.00 Defense");
        }

        System.out.println("======================");
    }
}