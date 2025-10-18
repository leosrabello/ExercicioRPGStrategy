public interface Weapon {
    String getName();
    int getBaseDamage();
    void useEffect(Character target, BattleContext context);
    boolean canEquip(Character character);
    int getManaCost();
}