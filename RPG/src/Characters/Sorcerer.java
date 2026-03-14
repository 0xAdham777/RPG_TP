package Characters;
import Characters.Character;

public class Sorcerer extends Character {

    private int Mana;
    private int MaxMana;
    private int MagicPower;

    public Sorcerer(String name, int maxHP, int maxMana, int magicPower) {
        super(name, maxHP);
        this.MaxMana = maxMana;
        this.Mana = maxMana;
        this.MagicPower = magicPower;
    }

    @Override
    public void Attack(Character target) {

        int damage = MagicPower * 2;

        System.out.println(GetName() + " casts magic attack on " + target.GetName());

        target.TakeDamage(damage);
    }

    public boolean UseMana(int amount) {

        if (Mana < amount) {
            System.out.println("Not enough mana!");
            return false;
        }

        Mana -= amount;
        return true;
    }
}