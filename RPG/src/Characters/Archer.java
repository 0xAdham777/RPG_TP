package Characters;
import Characters.Character;

public class Archer extends Character {

    private int Precision;
    private int Agility;

    public Archer(String name, int maxHP, int precision, int agility) {
        super(name, maxHP);
        this.Precision = precision;
        this.Agility = agility;
    }

    @Override
    public void Attack(Character target) {

        int damage = Precision * 2;

        // chance of critical hit
        if (Math.random() < 0.2) {
            damage *= 2;
            System.out.println("Critical Hit!");
        }

        System.out.println(GetName() + " shoots an arrow at " + target.GetName());

        target.TakeDamage(damage);
    }
}