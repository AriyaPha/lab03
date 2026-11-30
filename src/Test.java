public class Test {
    public static void main(String[] args) {
        RPGCharacter hero = new RPGCharacter("Arthur", 100.0);
        RPGCharacter enemy = new RPGCharacter("Goblin", 80.0);

        Sword excalibur = new Sword(30);
        Shield aegis = new Shield(15.0);

        hero.equipSword(excalibur);
        enemy.equipShield(aegis);

        hero.printStatus();
        enemy.printStatus();

        enemy.attack(hero);
        hero.attack(enemy);

        hero.levelUp();
        excalibur.levelUp();
        aegis.levelUp();

        hero.printStatus();
        enemy.printStatus();
    }
}