package game;

import model.characters.*;
import model.characters.Character;
import model.items.*;
import model.exceptions.*;

import javax.xml.stream.Location;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

/**
 * המחלקה הראשית של המשחק.
 * מנהלת את זרימת המשחק והאינטראקציה עם השחקן.
 */
public class Game {

    private Character player;
    private DungeonMap map;
    private Shop shop;
    private Scanner scanner;
    private boolean gameRunning;

    public Game() {
        this.scanner = new Scanner(System.in);
        this.gameRunning = false;
    }

    /**
     * מתחיל את המשחק.
     */
    public void start() {
        System.out.println("=================================");
        System.out.println("  Welcome to Dungeon Adventure!");
        System.out.println("=================================\n");

        createCharacter();
        initializeMap();
        initializeShop();

        gameRunning = true;
        gameLoop();
    }

    /**
     * TODO: מימוש createCharacter
     * מאפשר לשחקן לבחור סוג דמות וליצור אותה.
     */
    private void createCharacter() {
        // TODO: Implement this method
        String name = "";
        int o = 0;
        System.out.println("please enter name");
        name = scanner.nextLine();
        System.out.println("ENTER OPTION:1. Warrior, 2. Mage, 3. Archer ");
        o = scanner.nextInt();
        if (o == 1) {
            player = new Warrior(name);
        }
        if (o == 2) {
            player = new Mage(name);
        }
        if (o == 3) {
            player = new Archer(name);
        }
        // 1. בקש שם מהשחקן
        // 2. הצג אפשרויות: 1. Warrior, 2. Mage, 3. Archer
        // 3. צור את הדמות המתאימה
        System.out.println("Character creation - TODO");

        // Placeholder - create a Warrior by default
        player = new Warrior("Hero");
    }

    /**
     * TODO: מימוש initializeMap
     * יוצר את מפת המבוך עם כמה מיקומים.
     */
    private void initializeMap() {
        // TODO: Implement this method
        map = new DungeonMap();
        GameLocation gameLocation1 = new GameLocation("l1", "location1", "bridge", 3);
        GameLocation gameLocation2 = new GameLocation("l2", "location2", "house", 1);
        GameLocation gameLocation3 = new GameLocation("l3", "location3", "arena", 7);
        GameLocation gameLocation4 = new GameLocation("l4", "location4", "shop", 2);
        GameLocation gameLocation5 = new GameLocation("l4", "location5", "forest", 5);
        map.addLocation(gameLocation1);
        map.addLocation(gameLocation2);
        map.addLocation(gameLocation3);
        map.addLocation(gameLocation4);
        map.addLocation(gameLocation5);
        gameLocation1.addConnection(gameLocation2.getId());
        gameLocation2.addConnection(gameLocation4.getId());
        gameLocation4.addConnection(gameLocation5.getId());
        gameLocation5.addConnection(gameLocation3.getId());
        gameLocation5.addConnection(gameLocation1.getId());
        map.setBossLocation(gameLocation3.getId());
        map.setStartLocation(gameLocation2.getId());
        // 1. צור DungeonMap חדש
        // 2. הוסף לפחות 5 מיקומים
        // 3. חבר ביניהם
        // 4. הגדר נקודת התחלה ומיקום הבוס
        //  System.out.println("Map initialization - TODO");


    }

    /**
     * TODO: מימוש initializeShop
     * יוצר את החנות עם פריטים התחלתיים.
     */
    private void initializeShop() {
        // TODO: Implement this method
        Shop vshop = new Shop("The Adventurer’s Stockpile");
        Weapon ironSword = new Weapon(
                "Iron Sword",
                "A standard-issue blade forged from tempered iron.",
                5,
                150,
                Item.ItemRarity.COMMON,
                10,
                15,
                Weapon.WeaponType.SWORD
        );
        Weapon swiftFlightBow = new Weapon(
                "Swift-Flight Bow",
                "A flexible yew bow reinforced with leather grip.",
                3,
                220,
                Item.ItemRarity.UNCOMMON,
                8,
                22,
                Weapon.WeaponType.BOW
        );
        Weapon voidDagger = new Weapon(
                "Whisper of the Void",
                "A jagged shard of pure shadow. It doesn't cut flesh so much as erase it from existence.", // description
                1,                                           // weight
                12500,                                       // basePrice
                Item.ItemRarity.LEGENDARY,                        // rarity
                40,                                          // minDamage
                95,                                          // maxDamage
                Weapon.WeaponType.DAGGER                          // weaponType
        );
        Armor shadowHood = new Armor(
                "Shadow-Stitch Hood",
                "Enchanted silk that masks the wearer's presence in low light.",
                2,
                850,
                Item.ItemRarity.RARE,
                8,
                Armor.ArmorSlot.HEAD
        );
        Armor ironPlate = new Armor(
                "Heavy Iron Plate",
                "Thick, hand-beaten iron plates that offer solid protection.",
                20,
                450,
                Item.ItemRarity.COMMON,
                25,
                Armor.ArmorSlot.HEAD
        );
        Potion healingPotion = new Potion(
                "Standard Healing Draught",
                "A glowing red liquid that tastes like cherries and iron.",
                50,
                Item.ItemRarity.COMMON,
                Potion.PotionType.HEALTH,
                20,
                3
        );
        Potion dragonBlood = new Potion(
                "Berserker’s Dragon-Blood",
                "Boiling blood captured from a Great Drake. It smells of smoke and rage.",
                2500,
                Item.ItemRarity.LEGENDARY,
                Potion.PotionType.STRENGTH,
                75,
                5
        );
        vshop.addItemToShop(ironSword, 15);
        vshop.addItemToShop(dragonBlood, 3);
        vshop.addItemToShop(healingPotion, 7);
        vshop.addItemToShop(swiftFlightBow, 5);
        vshop.addItemToShop(shadowHood, 10);
        vshop.addItemToShop(voidDagger, 4);
        vshop.addItemToShop(ironPlate, 12);

        // 1. צור Shop חדש
        // 2. הוסף כמה נשקים, שריונים ושיקויים
        //System.out.println("Shop initialization - TODO");

        shop = new Shop("Village Shop");
    }

    /**
     * לולאת המשחק הראשית.
     */
    private void gameLoop() {
        while (gameRunning) {
            displayMenu();
            int choice = getPlayerChoice();
            handleChoice(choice);
        }

        System.out.println("\nThanks for playing Dungeon Adventure!");
    }

    /**
     * מציג את התפריט הראשי.
     */
    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. View Character");
        System.out.println("2. View Inventory");
        System.out.println("3. Move to Location");
        System.out.println("4. Visit Shop");
        System.out.println("5. Battle");
        System.out.println("6. Save & Quit");
        System.out.print("Choose: ");
    }

    /**
     * קורא בחירה מהשחקן.
     */
    private int getPlayerChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * TODO: מימוש handleChoice
     * מטפל בבחירת השחקן.
     */
    private void handleChoice(int choice) {
        // TODO: Implement this method
        // switch על choice וקרא למתודות המתאימות
        switch (choice) {
            case 1:
                viewCharacter();
                break;
            case 2:
                viewInventory();
                break;
            case 3:
                moveToLocation();
                break;
            case 4:
                visitShop();
                break;
            case 5:
                startBattle();
                break;
            case 6:
                gameRunning = false;
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    /**
     * TODO: מימוש viewCharacter
     * מציג מידע על הדמות.
     */
    private void viewCharacter() {
        // TODO: Implement this method
        System.out.println("\n" + player.toString());
    }

    /**
     * TODO: מימוש viewInventory
     * מציג את המלאי של השחקן.
     */
    private void viewInventory() {
        // TODO: Implement this method
        ArrayList<Item> playerInventory = player.getInventory();
        for (Item item : playerInventory) {
            System.out.println(item.toString());
        }

        // הצג את כל הפריטים במלאי
        // System.out.println("\nInventory display - TODO");
    }

    /**
     * TODO: מימוש moveToLocation
     * מאפשר לשחקן לזוז למיקום אחר.
     */
    private void moveToLocation() {
        // TODO: Implement this method
        ArrayList<GameLocation> AccessAbleLocations = map.getAccessibleLocations();
        for (GameLocation gameLocation : AccessAbleLocations) {
            System.out.println(gameLocation.toString());
        }
        System.out.println("enter location id of the location you want to move to");
        String locationId = scanner.nextLine();
        try {
            map.moveTo(locationId);
        } catch (InvalidActionException e) {
            System.out.println(e.getMessage());
        }

        // 1. הצג מיקומים נגישים
        // 2. בקש בחירה מהשחקן
        // 3. הזז את השחקן
        System.out.println("\nMove to location - TODO");
    }

    /**
     * TODO: מימוש visitShop
     * מאפשר לשחקן לקנות ולמכור בחנות.
     */
    private void visitShop() {
        // TODO: Implement this method
        String itemName = "";
        System.out.println("enter 1 to buy and 2 to sell ");
        int option = scanner.nextInt();
        if (option == 1) {
            System.out.println("enter the items name that you want to buy ");
            itemName = scanner.nextLine();
            try {
                shop.buyItem(player, itemName);
            } catch (InsufficientGoldException | ItemNotFoundException | InventoryFullException e) {
                System.out.println(e.getMessage());
            }


        } else {
            System.out.println("enter the items name that you want to sell ");
            itemName = scanner.nextLine();
            try {
                shop.sellItem(player, itemName);
            } catch (ItemNotFoundException e) {
                throw new RuntimeException(e);
            } catch (InvalidActionException e) {
                throw new RuntimeException();
            }

        }

        System.out.println("\nShop visit - TODO");
    }

    /**
     * TODO: מימוש startBattle
     * מתחיל קרב עם אויב.
     */
    private void startBattle() {
        // TODO: Implement this method
        Random rnd = new Random();
        Character enemy = null;
        int chosenEnemy = rnd.nextInt(1, 4);
        if (chosenEnemy == 1) {
            enemy = new Mage("Ignis");
        }
        if (chosenEnemy == 2) {
            enemy = new Warrior("Gorgos");
        } else {
            enemy = new Archer("Artemis");
        }
        BattleSystem battleSystem = new BattleSystem(player, enemy);

        // 1. צור אויב (דמות אקראית)
        // 2. צור BattleSystem
        // 3. הרץ את הקרב
        System.out.println("\nBattle - TODO");
    }

    /**
     * נקודת הכניסה למשחק.
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}
