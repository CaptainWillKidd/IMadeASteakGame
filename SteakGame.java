import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class SteakGame {
    private static final String SAVE_FILE = "game_results.txt";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayWelcome();
        String playerName = askPlayerName();
        Player player = new Player(playerName);
        showSavedResult();
        playGame(player);
        saveGameResult(player);
        System.out.println("Thanks for playing. Goodbye!");
    }

    private static void displayWelcome() {
        System.out.println("==========================================");
        System.out.println("       WELCOME TO I MADE A STEAK");
        System.out.println("==========================================");
        System.out.println("You are a chef searching for the perfect steak.");
        System.out.println("Make decisions in the Legendary Restaurant and forest to find your prize.");
        System.out.println();
    }

    private static String askPlayerName() {
        System.out.print("Enter your chef name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = "Chef";
        }
        System.out.println("Hello, " + name + "! Let the hunt for the perfect steak begin.\n");
        return name;
    }

    private static void showSavedResult() {
        Path path = Path.of(SAVE_FILE);
        if (Files.exists(path)) {
            try {
                System.out.println("Previous game summary:");
                Files.lines(path).forEach(System.out::println);
                System.out.println();
            } catch (IOException e) {
                System.out.println("Unable to read the saved game file.");
            }
        }
    }

    private static void playGame(Player player) {
        boolean keepPlaying = true;

        while (player.getHealth() > 0 && keepPlaying) {
            System.out.println("Choose your next destination:");
            System.out.println("1. Visit the Legendary Restaurant");
            System.out.println("2. Walk through the enchanted forest");
            System.out.print("Enter your choice (1 or 2): ");
            int choice = getChoice(1, 2);
            clearConsole();

            if (choice == 1) {
                exploreRestaurant(player);
            } else {
                enterForest(player);
            }

            if (player.getHealth() <= 0) {
                System.out.println("You have lost all your health. Game over.");
                break;
            }

            keepPlaying = askContinue();
            clearConsole();
        }

        printFinalStats(player);
    }

    private static void exploreRestaurant(Player player) {
        System.out.println("You enter the Legendary Restaurant and see a variety of dishes.");
        System.out.println("1. Order the signature steak");
        System.out.println("2. Ask the chef for recommendations");
        System.out.println("3. Leave the restaurant");
        System.out.print("Enter your choice (1, 2, or 3): ");
        int choice = getChoice(1, 3);
        System.out.println();

        if (choice == 1) {
            if (Math.random() < 0.5) {
                player.changeHealth(-100);
                System.out.println("They give you a disappointing meal and you died of food poisoning.");
            } else {
                player.addScore(20);
                player.addItem("Rare Steak");
                System.out.println("You ate a rare steak! +20 points");
                System.out.println("Inventory: " + player.getInventory());
            }
        } else if (choice == 2) {
            System.out.println("The chef recommends the signature steak.");
            System.out.print("Do you want to order it? (1. Yes, 2. No): ");
            int orderChoice = getChoice(1, 2);
            if (orderChoice == 1) {
                if (Math.random() < 0.5) {
                    player.changeHealth(-100);
                    System.out.println("The chef knows the secret of the perfect steak, but you don't know it.");
                    System.out.println("He knows that you are not ready for the perfect steak, so he gives you a disappointing meal and you died of food poisoning.");
                } else {
                    player.addScore(20);
                    player.addItem("Rare Steak");
                    System.out.println("The chef knows the secret of the perfect steak, and you are ready for it.");
                    System.out.println("You ate a rare steak! +20 points");
                    System.out.println("Inventory: " + player.getInventory());
                }
            } else {
                System.out.println("You decide not to order the steak and leave the restaurant.");
            }

        } else {
            System.out.println("You leave the restaurant and keep searching for steak elsewhere.");
        }

        System.out.println(player.getStatus());
    }

    private static void enterForest(Player player) {
        System.out.println("You walk into the enchanted forest and hear a growl, maybe a animal that have a good taste.");
        System.out.println("1. Fight the forest beast");
        System.out.println("2. Sneak past the beast");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = getChoice(1, 2);
        System.out.println();

        if (choice == 1) {
            GameAction beast = new Enemy("Forest Beast", 15, 20);
            beast.performAction(player);
        } else {
            player.addScore(10);
            player.addItem("Herbs and Spices");
            System.out.println("You sneak past the beast and discover Herbs and Spices.");
            System.out.println("Inventory: " + player.getInventory());
        }
    }

    private static boolean askContinue() {
        System.out.println();
        System.out.println("Would you like to continue fiding for the perfect steak?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = getChoice(1, 2);
        return choice == 1;
    }

    private static void printFinalStats(Player player) {
        System.out.println("==========================================");
        System.out.println("              FINAL GAME SUMMARY");
        System.out.println("==========================================");
        System.out.println("Player: " + player.getName());
        System.out.println("Health: " + player.getHealth());
        System.out.println("Score: " + player.getScore());
        System.out.println("Inventory: " + player.getInventory());

        if (player.hasItem("Rare Steak")) {
            System.out.println("Congratulations! You found the rare steak.");
            if (player.hasItem("Herbs and Spices")) {
                System.out.println("You have found the rare steak and the perfect seasoning!");
            }
            if (player.hasItem("Herbs and Spices")) {
                System.out.println("You can now cook the perfect steak with the rare steak and herbs and spices you found!");
            } else {
                System.out.println("You found a rare steak, but you need the right seasoning to make it perfect.");
            }
            System.out.println("LOOK! I MADE A STEAK!");
        } else {
            System.out.println("You did not find the perfect steak this time.");
            System.out.println("Try again and explore a different path.");
        }

        System.out.println("==========================================");
    }

    private static int getChoice(int min, int max) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int choice = scanner.nextInt();
        if (choice < min || choice > max) {
            System.out.println("That choice is not valid. Please try again.");
            scanner.nextLine();
            return getChoice(min, max);
        }
        return choice;
    }

    private static void saveGameResult(Player player) {
        String result = "Player: " + player.getName() + System.lineSeparator()
                + "Final score: " + player.getScore() + System.lineSeparator()
                + "Health remaining: " + player.getHealth() + System.lineSeparator()
                + "Inventory: " + player.getInventory() + System.lineSeparator();
        try {
            Files.writeString(Path.of(SAVE_FILE), result);
        } catch (IOException e) {
            System.out.println("Unable to save the game result.");
        }
    }

    private static void clearConsole() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }
}
