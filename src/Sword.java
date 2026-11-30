class Sword {
    private double baseDamage;
    private int level;

    Sword(double baseDamage) {
        this.baseDamage = baseDamage;
        this.level = 1;
    }

    void levelUp() {
        this.level++;
    }

    double getDamage() {
        return baseDamage * (1.0 + 0.1 * level);
    }

    double getRunSpeedDecrease(double baseRunSpeed) {
        return baseRunSpeed * (0.1 + 0.04 * level);
    }

    int getLevel() {
        return level;
    }
}