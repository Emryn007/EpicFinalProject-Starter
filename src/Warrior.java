/**
 * A character that uses a powerful sword attack.
 */
public class Warrior extends Character {

    public Warrior(String name, int power) {
        super(name, power);
    }

    @Override
    public void useSpecialAbility() {
        System.out.println(getName()
                + " uses Crimson Slash with "
                + getPower() + " power!");
    }
}