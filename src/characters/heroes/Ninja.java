package characters.heroes;

import characters.Character;
import characters.Hero;

public class Ninja extends Hero{
    public Ninja() {
        super("Shadow Ninja", 1, 100, 35, 10);
    }

    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println(
                getName() + " attacked " +
                        enemy.getName() +
                        " with a Shadow Strike for " +
                        damage + " damage."
        );
    }
}
