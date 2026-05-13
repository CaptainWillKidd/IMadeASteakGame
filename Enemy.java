import java.util.Random;

public class Enemy implements GameAction {
    private String name;
    private int damage;
    private int reward;

    public Enemy(String name, int damage, int reward) {
        this.name = name;
        this.damage = damage;
        this.reward = reward;
    }

    @Override
    public String getActionName() {
        return "Fight " + name;
    }

    @Override
    public void performAction(Player player) {
        Random random = new Random();
        boolean playerWins = random.nextBoolean();

        System.out.println("A " + name + " appears and prepares to attack!");
        if (playerWins) {
            player.addScore(reward);
            player.changeHealth(-damage);
            System.out.println("You defeat the " + name + " and earn " + reward + " points.");
            System.out.println("You lose " + damage + " health in the battle.");
        } else {
            player.changeHealth(-damage - 10);
            System.out.println("The " + name + " is too strong.");
            System.out.println("You escape with your life but lose " + (damage + 10) + " health.");
        }

        System.out.println(player.getStatus());
    }
}
