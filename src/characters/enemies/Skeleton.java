package characters.enemies;

import characters.Character;
import characters.Enemy;

public class Skeleton extends Enemy {
    public Skeleton() {
        super("Skeleton Archer", 75, 25, 8);
    }
    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println(
                getName() + " attacked " +
                        enemy.getName() +
                        " with a Bone Strike for " +
                        damage + " damage."
        );
    }
}
