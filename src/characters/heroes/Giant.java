package characters.heroes;

import characters.Character;
import characters.Hero;

public class Giant extends Hero {
    public Giant() {
        super("Iron Giant", 1, 200, 15, 30);
    }

    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println(
                getName() + " attacked " +
                        enemy.getName() +
                        " with a Crushing Blow for " +
                        damage + " damage."
        );
    }
}
