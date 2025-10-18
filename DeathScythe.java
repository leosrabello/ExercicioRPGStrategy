public class DeathScythe implements Weapon {
    public String getName() { return "Foice da Morte"; }
    public int getBaseDamage() { return 20; }
    public int getManaCost() { return 20; }
    public boolean canEquip(Character c) { return c.strength >= 12 && c.intelligence >= 8; }
    public void useEffect(Character target, BattleContext context) {
        int lifeSteal = 10;
        context.getAttacker().health += lifeSteal;
        System.out.println(context.getAttacker().name + " drena " + lifeSteal + " de vida com a Foice da Morte.");
    }
}