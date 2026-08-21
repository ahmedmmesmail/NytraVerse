package characters.enemies;

import characters.Character;
import characters.Enemy;

public class Dragon extends Enemy {
    public Dragon() {
        super("Red Dragon", 250, 50, 25);
    }
    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println(
                getName() + " attacked " +
                        enemy.getName() +
                        " with a Fired Claw Strike for " +
                        damage + " damage."
        );
    }
}
