/**
 * A fantasy character that casts magic spells.
 */
public class Mage extends Character {

    public Mage(String name, int power) {
        super(name, power);
    }

    @Override
    public void useSpecialAbility() {
        System.out.println(getName()
                + " casts Crimson Fireball with "
                + getPower() + " power!");
    }
}