package game;

import model.characters.Character;
import model.exceptions.InvalidActionException;
import model.items.Item;
import model.items.Weapon;
import model.items.Armor;
import model.items.Potion;
import model.exceptions.InventoryFullException;
import model.exceptions.ItemNotFoundException;
import model.exceptions.InsufficientGoldException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * מחלקה המייצגת חנות במשחק.
 * מאפשרת קנייה ומכירה של פריטים.
 */
public class Shop {
    
    private String name;
    private ArrayList<Item> inventory;
    private HashMap<String, Integer> stock; // מיפוי שם פריט לכמות במלאי
    
    public Shop(String name) {
        this.name = name;
        this.inventory = new ArrayList<>();
        this.stock = new HashMap<>();
    }
    
    // ============================================================
    // TODO: ניהול מלאי החנות
    // ============================================================
    
    /**
     * TODO: מימוש addItemToShop
     * מוסיף פריט לחנות עם כמות מסוימת.
     * 
     * @param item הפריט להוספה
     * @param quantity הכמות
     */
    public void addItemToShop(Item item, int quantity) {
        // TODO: Implement this method
        if(inventory.contains(item)){
            stock.put(item.getName(),stock.get(item.getName())+quantity);
        }
        else {
            stock.put(item.getName(),quantity);
            inventory.add(item);
        }
        // 1. הוסף את הפריט ל-inventory (אם לא קיים)
        // 2. עדכן את הכמות ב-stock (הוסף לכמות הקיימת או צור חדש)
     //   throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש getAvailableItems
     * מחזיר רשימה של כל הפריטים הזמינים (שיש מהם במלאי).
     * 
     * @return רשימת פריטים זמינים
     */
    public ArrayList<Item> getAvailableItems() {
        // TODO: Implement this method
        ArrayList<Item> availableItems=new ArrayList<>();
        for (Item it : inventory) {
            if (stock.get(it.getName()) > 0) {
                availableItems.add(it);
            }
        }
        return availableItems;

       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש getItemsByCategory
     * מחזיר פריטים לפי קטגוריה (Weapon, Armor, Potion).
     * השתמש ב-instanceof.
     * 
     * @param category שם הקטגוריה ("weapon", "armor", "potion")
     * @return רשימת פריטים מהקטגוריה
     */
    public ArrayList<Item> getItemsByCategory(String category) {
        // TODO: Implement this method
        ArrayList<Item>items=new ArrayList<>();
        for (Item item : inventory) {
            if (category.equals("Weapon") && item instanceof Weapon) {
                items.add(item);
            }
            if (category.equals("Potion") && item instanceof Potion) {
                items.add(item);
            }
            if (category.equals("Armor") && item instanceof Armor) {
                items.add(item);
            }
        }
        return items;
       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    // ============================================================
    // TODO: קנייה ומכירה
    // ============================================================
    
    /**
     * TODO: מימוש buyItem
     * השחקן קונה פריט מהחנות.
     * 
     * @param customer השחקן הקונה
     * @param itemName שם הפריט לקנייה
     * @return הפריט שנקנה
     * @throws ItemNotFoundException אם הפריט לא קיים בחנות
     * @throws InsufficientGoldException אם אין מספיק זהב
     * @throws InventoryFullException אם המלאי של השחקן מלא
     */
    public Item buyItem(Character customer, String itemName) 
            throws ItemNotFoundException, InsufficientGoldException, 
                   InventoryFullException {
        // TODO: Implement this method
        // 1. חפש את הפריט ב-inventory לפי שם
        Item itemToBuy = null;
        for (Item item : inventory) {
            if (item.getName().equals(itemName)) {
                itemToBuy = item;
                break;
            }
        }

        if (itemToBuy == null || stock.getOrDefault(itemName, 0) <= 0) {
            throw new ItemNotFoundException(itemName);
        }

        int price = itemToBuy.getBuyPrice();
        if (customer.getGold() < price) {
            throw new InsufficientGoldException(price, customer.getGold());
        }

        // Perform transaction
        customer.spendGold(price);
        customer.addItem(itemToBuy);
        stock.put(itemName, stock.get(itemName) - 1);

        return itemToBuy;

        // 2. בדוק שיש מלאי (stock > 0)
        // 3. בדוק שיש לשחקן מספיק זהב
        // 4. בדוק שיש מקום במלאי של השחקן
        // 5. בצע את העסקה: הורד זהב, הוסף פריט לשחקן, הפחת מלאי
       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש sellItem
     * השחקן מוכר פריט לחנות.
     * 
     * @param seller השחקן המוכר
     * @param itemName שם הפריט למכירה
     * @return כמות הזהב שהתקבלה
     * @throws ItemNotFoundException אם הפריט לא נמצא במלאי השחקן
     * @throws InvalidActionException אם הפריט לא ניתן למכירה
     */
    public int sellItem(Character seller, String itemName)
            throws ItemNotFoundException, InvalidActionException {
        // TODO: Implement this method
        Item soldItem=null;

        ArrayList<Item>sellerInventory=seller.getInventory();
        for(Item item:sellerInventory){

            if(item.getName().equals(itemName)){
                soldItem=item;
                break;
            }
        }
        if(soldItem==null){
            throw new ItemNotFoundException(itemName);
        }
        if(!soldItem.isSellable()){
            throw new InvalidActionException("selling an item","item not for sale");
        }
        inventory.add(soldItem);
        int price= soldItem.getSellPrice();
        seller.addGold(price);
        seller.removeItem(itemName);
        return price;
        // 1. חפש את הפריט במלאי השחקן
        // 2. בדוק שהפריט ניתן למכירה (isSellable)
        // 3. הסר מהשחקן והוסף לחנות
        // 4. תן לשחקן את הזהב (getSellPrice)
      // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש getItemStock
     * מחזיר את כמות המלאי של פריט מסוים.
     * 
     * @param itemName שם הפריט
     * @return הכמות במלאי, או 0 אם לא קיים
     */
    public int getItemStock(String itemName) {
        // TODO: Implement this method
        return stock.get(itemName);
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש getTotalValue
     * מחשב את הערך הכולל של כל הפריטים בחנות.
     * 
     * @return הערך הכולל
     */
    public int getTotalValue() {
        // TODO: Implement this method
        // סכום של (מחיר קנייה * כמות) לכל פריט
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    // ============================================================
    // TODO: דוחות (שימוש ב-HashMap)
    // ============================================================
    
    /**
     * TODO: מימוש getInventoryReport
     * מחזיר HashMap עם דוח מלאי: שם פריט -> מידע (מחיר וכמות).
     * 
     * @return HashMap של (String -> String) בפורמט "Price: X, Stock: Y"
     */
    public HashMap<String, String> getInventoryReport() {
        // TODO: Implement this method
        int amount=0;
        int buyPrice=0;
        HashMap<String, String> InventoryReport=new HashMap<>();
        for (Item it : inventory) {
            amount = stock.get(it);
            buyPrice = it.getBuyPrice();
            InventoryReport.put("Price:" + buyPrice, "Stock:" + amount);
        }
        return InventoryReport;
       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש getPriceComparison
     * משווה מחירים בין קנייה למכירה.
     * 
     * @return HashMap של (String -> int[]) כאשר [0]=buyPrice, [1]=sellPrice
     */
    public HashMap<String, int[]> getPriceComparison() {
        // TODO: Implement this method
        int []arr=new int[2];
        HashMap<String, int[]> PriceComparison=new HashMap<>();
        for (Item it : inventory) {
            int bprice = it.getBuyPrice();
            int sprice = it.getSellPrice();
            arr[0] = bprice;
            arr[1] = sprice;
            PriceComparison.put(it.getName(), arr);
        }
        return PriceComparison;
       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getUniqueItemCount() {
        return inventory.size();
    }
    
    public int getTotalItemCount() {
        int total = 0;
        for (int count : stock.values()) {
            total += count;
        }
        return total;
    }
    
    @Override
    public String toString() {
        return String.format("Shop: %s | Items: %d unique, %d total",
            name, getUniqueItemCount(), getTotalItemCount());
    }
}
