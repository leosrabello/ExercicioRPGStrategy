import java.util.List;

public class BattleContext {
    private Character attacker;
    private List<Character> allies;
    private List<Character> enemies;

    public BattleContext(Character attacker, List<Character> allies, List<Character> enemies) {
        this.attacker = attacker;
        this.allies = allies;
        this.enemies = enemies;
    }

    public Character getAttacker() { return attacker; }
    public List<Character> getEnemiesOf(Character target) { return enemies; }
}