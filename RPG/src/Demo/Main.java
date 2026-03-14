package Demo;
import Characters.Character;
import Characters.Archer;
import Characters.Warrior;
import Characters.Sorcerer;
import Abilities.Ability;
import Abilities.Heal;
import Abilities.FireBall;


public class Main
{
    public static void main(String[] args) {

        // Create characters
        Character warrior = new Warrior("Thor", 120, 10, 3);
        Character sorcerer = new Sorcerer("Merlin", 100, 50, 12);

        // Create abilities
        Ability fireball = new FireBall(10, 25);
        Ability heal = new Heal(20);

        // Assign abilities
        sorcerer.AddAbility(fireball);
        sorcerer.AddAbility(heal);

        // Show initial state
        System.out.println("===== Initial State =====");
        warrior.displayStatus();
        sorcerer.displayStatus();

        System.out.println("\n===== Combat Start =====");

        // Turn 1
        System.out.println("\n--- Turn 1 ---");
        warrior.Attack(sorcerer);

        warrior.displayStatus();
        sorcerer.displayStatus();

        // Turn 2
        System.out.println("\n--- Turn 2 ---");
        sorcerer.UseAbility(0, warrior); // Fireball

        warrior.displayStatus();
        sorcerer.displayStatus();

        // Turn 3
        System.out.println("\n--- Turn 3 ---");
        sorcerer.UseAbility(1, sorcerer); // Heal

        warrior.displayStatus();
        sorcerer.displayStatus();

        // Turn 4
        System.out.println("\n--- Turn 4 ---");
        warrior.Attack(sorcerer);

        warrior.displayStatus();
        sorcerer.displayStatus();

        // End condition
        System.out.println("\n===== Final Result =====");

        if (!warrior.IsAlive())
            System.out.println(warrior.GetName() + " is defeated!");

        if (!sorcerer.IsAlive())
            System.out.println(sorcerer.GetName() + " is defeated!");

        if (warrior.IsAlive() && sorcerer.IsAlive())
            System.out.println("Both characters are still alive!");
    }
}
