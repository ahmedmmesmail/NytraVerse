package characters.enemies;

import characters.Character;
import characters.Enemy;

public class Goblin extends Enemy {
    public Goblin() {
        super("Goblin Scout", 60, 15, 5);
    }
    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println(
                getName() + " attacked " +
                        enemy.getName() +
                        " with a Dirty Stab for " +
                        damage + " damage."
        );
    }
}
