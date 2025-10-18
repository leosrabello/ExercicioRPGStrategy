public class StunEffect extends StatusEffect {
    public StunEffect(int duration) {
        super("Atordoado", duration);
    }

    @Override
    public void apply(Character target) {
        duration--;
        System.out.println(target.name + " está atordoado e perde o turno.");
    }
}