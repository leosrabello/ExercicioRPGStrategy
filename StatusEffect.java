public abstract class StatusEffect {
    protected String name;
    protected int duration;

    public StatusEffect(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    public abstract void apply(Character target);

    public boolean isFinished() { return duration <= 0; }

    public String getName() { return name; }
}