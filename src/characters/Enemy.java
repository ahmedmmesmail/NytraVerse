package characters;

public class Enemy {
    private String name;
    private int health;
    private int attack;
    private int defense;

    public Enemy(
            String name,
            int health,
            int attack,
            int defense
    ) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
    }

    public void setName(String name) {
        this.name = name;
    }

    protected void setHealth(int health) {
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public void attack(Hero hero) {
        int damage = this.attack - hero.getDefense();
        if (damage < 0) damage = 0;
        hero.setHealth(hero.getHealth() - damage);
        System.out.println("\n" + this.getName() +
                " damaged " + hero.getName() +
                " (you) by " + damage + "."
        );
    }
}
