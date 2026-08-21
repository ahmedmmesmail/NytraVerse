package characters.enemies;

import characters.Character;
import characters.Enemy;

public class Orc extends Enemy {
    public Orc() {
        super("Orc Warrior", 130, 30, 15);
    }
    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println(
                getName() + " attacked " +
                        enemy.getName() +
                        " with a Brutal Smash for " +
                        damage + " damage."
        );
    }
}
