package Design_Patterns.Stratergy_Pattern.Q2;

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
class Spawner{
    public void spawnEnemy(Enemy e){
        System.out.println( e.getHealth());
       System.out.println(e.getAttackDamage());
        e.attack();
    }
}
public class Main {
    public static void main(String[] args) {
        Enemy e = new Zombie();
        Spawner sp = new Spawner();
        sp.spawnEnemy(e);
    }
}
