public class BurnEffect extends StatusEffect {
    private int damagePerTurn;

    public BurnEffect(int dmg, int duration) {
        super("Queimadura", duration);
        this.damagePerTurn = dmg;
    }

    @Override
    public void apply(Character target) {
        target.takeDamage(damagePerTurn);
        duration--;
        System.out.println(target.name + " sofre queimadura de " + damagePerTurn + " de HP.");
    }
}