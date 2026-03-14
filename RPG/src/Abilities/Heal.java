package Abilities;
import Abilities.Ability;
import Characters.Character;

public class Heal extends Ability
{

    private int HealAmount;

    public Heal(int healAmount)
    {
        super("Heal");
        this.HealAmount = healAmount;
    }

    @Override
    public void Use(Character user, Character target) {

        System.out.println(user.GetName() + " uses Heal on " + target.GetName());

        target.Heal(HealAmount);

        System.out.println(target.GetName() + " recovers " + HealAmount + " HP.");
    }
}