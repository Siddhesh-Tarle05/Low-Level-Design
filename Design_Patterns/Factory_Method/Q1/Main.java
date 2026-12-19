package Design_Patterns.Factory_Method.Q1;

abstract class Enemy {
    private int health;
    private final int attackDamage;

    Enemy(int health, int attackDamage) {
        this.health = health;
        this.attackDamage = attackDamage;
    }

    public void receiveDamage(int damage) {
        if (damage > 0) {
            health = Math.max(0, health - damage);
        }
    }

    public int getHealth() {
        return health;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public abstract void attack();
}
class Zombie extends Enemy {
    Zombie() {
        super(100, 15);
    }

    @Override
    public void attack() {
        System.out.println("Bites the player");
    }
}
abstract class Spawner {

    protected abstract Enemy createEnemy();

    public Enemy spawnEnemy() {
        Enemy e = createEnemy();

        System.out.println(e.getHealth());
        System.out.println(e.getAttackDamage());

        e.attack();

        return e;
    }
}
class ZombieSpawner extends Spawner {
    @Override
    protected Enemy createEnemy() {
        return new Zombie();
    }
}
public class Main {
    public static void main(String[] args) {

        Spawner sp = new ZombieSpawner();

        Enemy e1 = sp.spawnEnemy();
        Enemy e2 = sp.spawnEnemy();

        e1.receiveDamage(40);

        System.out.println(e1.getHealth());
        System.out.println(e2.getHealth());
    }
}