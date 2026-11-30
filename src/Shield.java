class Shield {
    private double baseDefense;
    private int level;

    Shield(double baseDefense) {
        this.baseDefense = baseDefense;
        this.level = 1;
    }

    void levelUp() {
        this.level++;
    }

    double getDefense() {
        return baseDefense * (1.0 + 0.05 * level);
    }

    double getRunSpeedDecrease(double baseRunSpeed) {
        return baseRunSpeed * (0.1 + 0.08 * level);
    }

    int getLevel() {
        return level;
    }
}