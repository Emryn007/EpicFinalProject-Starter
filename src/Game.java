import java.util.Scanner;
import java.util.ArrayList;
/**
 * Controls the main game flow and menu system.
 *
 * Student Notes:
 * - This class handles the main menu and user choices.
 * - You will expand this class throughout the project.
 * - Keep major game flow here, and move detailed logic into other classes later.
 */
public class Game {

    private Scanner input;
    private Player player;
    private boolean running;
    private ArrayList<Item> inventory = new ArrayList<>();
    private ArrayList<Character> characters = new ArrayList<>();
    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        running = true;
    }

    /**
     * Starts the game loop.
     */
    public void start() {
        Utils.printHeader("Welcome to Tyler Green's Epic Adventure");

        while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");

            switch (choice) {
                case 1:
                    createPlayer();
                    break;
                case 2:
                    chooseGameMode();
                    break;
                case 3:
                    viewPlayer();
                    break;
                case 4:
                    runPlaceholderAction();
                    break;
                case 5:
                    exitGame();
                    break;
                case 6:
                    createItem();
                    break;
                case 7:
                    viewInventory();
                    break;
                case 8:
                    createCharacter();
                    break;
                case 9:
                    showCharacterAbilities();
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid menu option.");
            }
        }

        input.close();
    }

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Choose Game Theme");
        System.out.println("3. View Player");
        System.out.println("4. Start Placeholder Action");
        System.out.println("5. Exit");
        System.out.println("6. Create Inventory Item");
        System.out.println("7. View Inventory");
        System.out.println("8. Create Fantasy Character");
        System.out.println("9. View Characters and Use Abilities");
        System.out.println("================================");
    }

    /**
     * Creates a player if one does not already exist.
     */
    private void createPlayer() {
        if (player != null) {
            System.out.println("A player has already been created.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Enter your player name: ");
        player = new Player(name);

        System.out.println("Player created successfully.");
        System.out.println("Welcome, " + player.getName() + "!");
    }

    /**
     * Allows the user to choose a theme for the project.
     */
    private void chooseGameMode() {
        if (player == null) {
            System.out.println("Create a player first before choosing a theme.");
            return;
        }

        System.out.println();
        System.out.println("Choose your theme:");
        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");

        int choice = Utils.readInt(input, "Enter your theme choice: ");

        switch (choice) {
            case 1:
                player.setGameMode(GameMode.FANTASY_DUNGEON);
                break;
            case 2:
                player.setGameMode(GameMode.CYBER_HACKER);
                break;
            case 3:
                player.setGameMode(GameMode.SPACE_EXPLORER);
                break;
            default:
                System.out.println("Invalid theme choice.");
                return;
        }

        System.out.println("Theme selected: " + player.getGameMode().getDisplayName());
    }

    /**
     * Displays current player information.
     */
    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Theme: " + (player.getGameMode() == null
                ? "Not selected"
                : player.getGameMode().getDisplayName()));
    }

    /**
     * Placeholder method students can replace with real features later.
     */
    private void runPlaceholderAction() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }

        System.out.println(player.getName() + " is getting ready for future missions...");
        System.out.println("This is a placeholder for later gameplay features.");
    }

    /**
     * Ends the game loop.
     */
    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
    /**
     * Creates an item and stores it in the inventory collection.
     */
    private void createItem() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }

        String name = Utils.readNonEmptyString(
                input, "Enter item name: ");
        String description = Utils.readNonEmptyString(
                input, "Enter item description: ");

        Item item = new Item(name, description);
        inventory.add(item);

        System.out.println("Item added: " + item.getName());
    }

    /**
     * Displays all items stored in the inventory.
     */
    private void viewInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Your inventory is empty.");
            return;
        }

        Utils.printHeader("INVENTORY");

        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ". " + inventory.get(i));
        }

        System.out.println("Total items: " + inventory.size());
    }
    /**
     * Creates a Warrior or Mage using a parent reference.
     */
    private void createCharacter() {
        System.out.println("1. Warrior");
        System.out.println("2. Mage");

        int type = Utils.readInt(input, "Choose character type: ");

        if (type != 1 && type != 2) {
            System.out.println("Invalid character type.");
            return;
        }

        String name = Utils.readNonEmptyString(
                input, "Enter character name: ");

        Character character;

        if (type == 1) {
            character = new Warrior(name, 25);
        } else {
            character = new Mage(name, 30);
        }

        characters.add(character);
        System.out.println("Created " + character.getSummary());
    }

    /**
     * Calls each character's overridden ability.
     */
    private void showCharacterAbilities() {
        if (characters.isEmpty()) {
            System.out.println("No characters created yet.");
            return;
        }

        Utils.printHeader("FANTASY CHARACTERS");

        for (Character character : characters) {
            System.out.println(character.getSummary());
            character.useSpecialAbility();
            System.out.println();
        }
    }
}
