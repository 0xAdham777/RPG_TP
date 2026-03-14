package Abilities;
import Characters.Character;

public abstract class Ability
{

    private String Name;

    public Ability(String name)
    {
        this.Name = name;
    }

    public String GetName()
    {
        return Name;
    }

    public abstract void Use(Character user, Character target);

    @Override
    public String toString()
    {
        return "Ability : " + Name;
    }
}
