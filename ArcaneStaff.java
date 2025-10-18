public class ArcaneStaff implements Weapon {
    public String getName() { return "Cajado Arcano"; }
    public int getBaseDamage() { return 8; }
    public int getManaCost() { return 25; }
    public boolean canEquip(Character c) { return c.intelligence >= 12; }
    public void useEffect(Character target, BattleContext context) {
        target.applyEffect(new BurnEffect(10, 2));
    }
}