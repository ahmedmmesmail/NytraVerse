package characters;

public class Hero {
    private String name;
    private int level;
    private int health;
    private int attack;
    private int defense;

    public Hero(
            String name,
            int level,
            int health,
            int attack,
            int defense
    ) {
        this.name = name;
        this.level = level;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    protected void setHealth(int health) {
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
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

    public void attack(Enemy enemy) {
        int damage = this.attack - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println("\n" + this.getName() +
                " damaged " + enemy.getName() +
                " (enemy) by " + damage + "."
        );
    }
}