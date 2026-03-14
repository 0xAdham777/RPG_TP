package Characters;
import Abilities.Ability;


public abstract class Character
{
    private String Name;
    private int Level;
    private int CurrentHP;
    private int MaxHP;

    private Ability[] Abilities = new Ability[2];

    private int AbilityCount = 0;

    public Character(String Name, int MaxHP)
    {
        this.Name = Name;
        this.Level = 1;
        this.MaxHP = MaxHP;
        this.CurrentHP = MaxHP;
    }

    // Getters
    public String GetName()
    {
        return Name;
    }

    public int GetLevel()
    {
        return Level;
    }

    public int GetCurrentHP()
    {
        return CurrentHP;
    }

    public int GetMaxHP()
    {
        return MaxHP;
    }

    // Check if character is alive
    public boolean IsAlive()
    {
        return CurrentHP > 0;
    }

    // Receive damage
    public void TakeDamage(int damage)
    {

        if (damage < 0) return;

        CurrentHP -= damage;

        if (CurrentHP < 0)
            CurrentHP = 0;

        System.out.println(GetName() + " takes " + damage + " damage.");
    }

    // Heal character
    public void Heal(int amount)
    {

        if (amount < 0) return;

        CurrentHP += amount;

        if (CurrentHP > MaxHP)
            CurrentHP = MaxHP;

        System.out.println(Name + " heals " + amount + " HP.");
    }

    // Level up
    public void LevelUp() {
        Level++;
        MaxHP += 10;
        CurrentHP = MaxHP;

        System.out.println(Name + " leveled up to level " + Level);
    }

    // Add ability
    public void AddAbility(Ability ability) {

        if (AbilityCount >= 2) {
            System.out.println("Cannot add more abilities.");
            return;
        }

        Abilities[AbilityCount] = ability;
        AbilityCount++;

        System.out.println(Name + " learned ability: " + ability.GetName());
    }

    // Use ability
    public void UseAbility(int index, Character target) {

        if (index < 0 || index >= AbilityCount) {
            System.out.println("Invalid ability.");
            return;
        }

        Abilities[index].Use(this, target);
    }

    // Show character status
    public void displayStatus() {

        System.out.println("----- Character Status -----");
        System.out.println("Name: " + Name);
        System.out.println("Level: " + Level);
        System.out.println("HP: " + CurrentHP + "/" + MaxHP);
    }

    // Abstract attack (Polymorphism)
    public abstract void Attack(Character target);
}