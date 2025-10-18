public class BleedEffect extends StatusEffect {
    private int damagePerTurn;

    public BleedEffect(int dmg, int duration) {
        super("Sangramento", duration);
        this.damagePerTurn = dmg;
    }

    @Override
    public void apply(Character target) {
        target.takeDamage(damagePerTurn);
        duration--;
        System.out.println(target.name + " sangra e perde " + damagePerTurn + " de HP.");
    }
}