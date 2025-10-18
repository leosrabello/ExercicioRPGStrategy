public class LongSword implements Weapon {
    public String getName() { return "Espada Longa"; }
    public int getBaseDamage() { return 15; }
    public int getManaCost() { return 0; }
    public boolean canEquip(Character c) { return c.strength >= 10; }
    public void useEffect(Character target, BattleContext context) {
        if (Math.random() < 0.3) target.applyEffect(new BleedEffect(5, 3));
    }
}