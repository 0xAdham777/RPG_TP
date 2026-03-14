package Abilities;
import Abilities.Ability;
import Characters.Character;

public class FireBall extends Ability
{

        private int ManaCost;
        private int Damage;

        public FireBall(int manaCost, int damage)
        {
            super("Fireball");
            this.ManaCost = manaCost;
            this.Damage = damage;
        }

        @Override
        public void Use(Characters.Character user, Character target)
        {

            System.out.println(user.GetName() + " casts Fireball on " + target.GetName());

            target.TakeDamage(Damage);

            System.out.println(target.GetName() + " takes " + Damage + " damage.");
        }
}


