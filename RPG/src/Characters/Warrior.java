package Characters;
import Characters.Character;

public class Warrior extends Character
{

    private int Strength;
    private int Defense;

    public Warrior(String name, int maxHP, int strength, int defense) {
        super(name, maxHP);
        this.Strength = strength;
        this.Defense = defense;
    }

    @Override
    public void Attack(Character target) {

        int damage = Strength * 2;

        System.out.println(GetName() + " attacks " + target.GetName());

        target.TakeDamage(damage);
    }

    @Override
    public void TakeDamage(int damage) {

        int reducedDamage = damage - Defense;

        if (reducedDamage < 0)
            reducedDamage = 0;

        super.TakeDamage(reducedDamage);
    }
}