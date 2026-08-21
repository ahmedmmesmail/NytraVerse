package characters.heroes;

import characters.Character;
import characters.Hero;

public class Warrior extends Hero {
    public Warrior() {
        super("Brave Knight", 1, 150, 25, 20);
    }

    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println(
                getName() + " attacked " +
                        enemy.getName() +
                        " with a Powerful Strike for " +
                        damage + " damage."
        );
    }
}
