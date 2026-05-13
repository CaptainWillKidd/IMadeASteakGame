import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private int health;
    private int score;
    private List<String> inventory;

    public Player(String name) {
        this.name = name;
        this.health = 100;
        this.score = 0;
        this.inventory = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void changeHealth(int amount) {
        this.health += amount;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public int getScore() {
        return score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public void addItem(String item) {
        this.inventory.add(item);
    }

    public boolean hasItem(String item) {
        return this.inventory.contains(item);
    }

    public List<String> getInventory() {
        return inventory;
    }

    public String getStatus() {
        return "Health: " + health + " | Score: " + score;
    }
}
