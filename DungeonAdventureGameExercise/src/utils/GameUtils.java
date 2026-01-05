package utils;

import model.characters.Character;
import model.items.Item;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * מחלקת עזר עם פונקציות שימושיות למשחק.
 * כאן נתרגל שימוש במחלקות אנונימיות ו-Comparator.
 */
public class GameUtils {
    
    // ============================================================
    // TODO: מיון פריטים (שימוש במחלקות אנונימיות)
    // ============================================================
    
    /**
     * TODO: מימוש sortItemsByPrice
     * ממיין רשימת פריטים לפי מחיר (מהזול ליקר).
     * השתמש ב-Comparator כמחלקה אנונימית!
     * 
     * @param items רשימת הפריטים למיון
     */
    public static void sortItemsByPrice(ArrayList<Item> items) {
        // TODO: Implement this method using anonymous Comparator
items.sort((item1, item2) -> Integer.compare(item1.getBuyPrice(),item2.getBuyPrice()));
        // items.sort(new Comparator<Item>() { ... });
       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש sortItemsByPriceDescending
     * ממיין רשימת פריטים לפי מחיר (מהיקר לזול).
     * השתמש ב-Comparator כמחלקה אנונימית!
     * 
     * @param items רשימת הפריטים למיון
     */
    public static void sortItemsByPriceDescending(ArrayList<Item> items) {
        // TODO: Implement this method using anonymous Comparator
        items.sort(new Comparator<Item>() {
            @Override
            public int compare(Item item1, Item item2) {
                return Integer.compare(item2.getBuyPrice(),item1.getBuyPrice());
            }
        });
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש sortItemsByRarity
     * ממיין רשימת פריטים לפי נדירות (מהנפוץ לנדיר ביותר).
     * סדר הנדירות: COMMON < UNCOMMON < RARE < EPIC < LEGENDARY
     * השתמש ב-ordinal() של ה-enum!
     *
     * @param items רשימת הפריטים למיון
     */
    public static void sortItemsByRarity(ArrayList<Item> items) {
        // TODO: Implement this method using anonymous Comparator
        items.sort(new Comparator<Item>() {
            @Override
            public int compare(Item item1, Item item2) {
                return Integer.compare(item1.getRarity().ordinal(),item2.getRarity().ordinal());
            }
        });
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש sortItemsByName
     * ממיין רשימת פריטים לפי שם (אלפביתי).
     * 
     * @param items רשימת הפריטים למיון
     */
    public static void sortItemsByName(ArrayList<Item> items) {
        // TODO: Implement this method using anonymous Comparator
        items.sort(new Comparator<Item>() {
            @Override
            public int compare(Item item1, Item item2) {
                return item1.getName().compareTo(item2.getName());
            }
        });
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש sortItemsByWeight
     * ממיין רשימת פריטים לפי משקל (מהקל לכבד).
     * 
     * @param items רשימת הפריטים למיון
     */
    public static void sortItemsByWeight(ArrayList<Item> items) {
        // TODO: Implement this method using anonymous Comparator
        items.sort(new Comparator<Item>() {
            @Override
            public int compare(Item item1, Item item2) {
                return Integer.compare(item1.getWeight(),item2.getWeight());
            }
        });
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    // ============================================================
    // TODO: מיון דמויות
    // ============================================================
    
    /**
     * TODO: מימוש sortCharactersByHealth
     * ממיין רשימת דמויות לפי בריאות נוכחית (מהנמוך לגבוה).
     * 
     * @param characters רשימת הדמויות למיון
     */
    public static void sortCharactersByHealth(ArrayList<Character> characters) {
        // TODO: Implement this method using anonymous Comparator
        characters.sort(new Comparator<Character>() {
            @Override
            public int compare(Character character1,Character character2) {
                return Integer.compare(character1.getCurrentHealth(),character2.getCurrentHealth());
            }
        });
      //  throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש sortCharactersByLevel
     * ממיין רשימת דמויות לפי רמה (מהגבוה לנמוך).
     * 
     * @param characters רשימת הדמויות למיון
     */
    public static void sortCharactersByLevel(ArrayList<Character> characters) {
        // TODO: Implement this method using anonymous Comparator
        characters.sort(new Comparator<Character>() {
            @Override
            public int compare(Character character1,Character character2) {
                return Integer.compare(character1.getLevel(),character2.getLevel());
            }
        });
       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    // ============================================================
    // TODO: סינון (Filtering)
    // ============================================================
    
    /**
     * ממשק פונקציונלי לסינון פריטים.
     */
    public interface ItemFilter {
        boolean accept(Item item);
    }
    
    /**
     * TODO: מימוש filterItems
     * מסנן רשימת פריטים לפי תנאי מסוים.
     * 
     * @param items רשימת הפריטים
     * @param filter הפילטר
     * @return רשימה חדשה עם הפריטים שעברו את הסינון
     */
    public static ArrayList<Item> filterItems(ArrayList<Item> items, ItemFilter filter) {
        // TODO: Implement this method
        ArrayList<Item>filteredItems=new ArrayList<>();
        for (Item item:items) {

            if(filter.accept(item)){
                filteredItems.add(item);
            }
        }
        return  filteredItems;
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש filterAffordableItems
     * מסנן פריטים שהשחקן יכול לקנות.
     * השתמש ב-filterItems עם מחלקה אנונימית!
     * 
     * @param items רשימת הפריטים
     * @param playerGold כמות הזהב של השחקן
     * @return רשימת פריטים שניתן לקנות
     */
    public static ArrayList<Item> filterAffordableItems(ArrayList<Item> items, int playerGold) {
        // TODO: Implement this method using anonymous ItemFilter

        // return filterItems(items, new ItemFilter() { ... });
        return filterItems(items, new ItemFilter() {
            @Override
            public boolean accept(Item item) {
               return playerGold>item.getBuyPrice();
            }
        });
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש filterByRarity
     * מסנן פריטים לפי נדירות מינימלית.
     * 
     * @param items רשימת הפריטים
     * @param minRarity הנדירות המינימלית
     * @return רשימת פריטים בנדירות המבוקשת או יותר
     */
    public static ArrayList<Item> filterByRarity(ArrayList<Item> items, 
                                                  Item.ItemRarity minRarity) {
        // TODO: Implement this method using anonymous ItemFilter
        return filterItems(items, new ItemFilter() {
            @Override
            public boolean accept(Item item) {
                return minRarity.getPriceMultiplier()<=item.getRarity().getPriceMultiplier();
            }
        });
       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש filterLightItems
     * מסנן פריטים קלים (עד משקל מסוים).
     * 
     * @param items רשימת הפריטים
     * @param maxWeight המשקל המקסימלי
     * @return רשימת פריטים קלים
     */
    public static ArrayList<Item> filterLightItems(ArrayList<Item> items, int maxWeight) {
        // TODO: Implement this method using anonymous ItemFilter
        return filterItems(items, new ItemFilter() {
            @Override
            public boolean accept(Item item) {
                return item.getWeight()<=maxWeight;
            }
        });
       // throw new UnsupportedOperationException("Not implemented yet");
    }
    
    // ============================================================
    // TODO: פונקציות עזר נוספות
    // ============================================================
    
    /**
     * TODO: מימוש findBestItem
     * מוצא את הפריט ה"טוב ביותר" לפי קריטריון מסוים.
     * 
     * @param items רשימת הפריטים
     * @param comparator הקריטריון להשוואה
     * @return הפריט הטוב ביותר, או null אם הרשימה ריקה
     */
    public static Item findBestItem(ArrayList<Item> items, Comparator<Item> comparator) {
        // TODO: Implement this method
        if(items.isEmpty()){
            return null;
        }
        items.sort(comparator);
        return items.getLast();
        // עבור על כל הפריטים ומצא את ה"גדול" ביותר לפי ה-comparator
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש calculateTotalWeight
     * מחשב את המשקל הכולל של כל הפריטים ברשימה.
     * 
     * @param items רשימת הפריטים
     * @return המשקל הכולל
     */
    public static int calculateTotalWeight(ArrayList<Item> items) {
        // TODO: Implement this method
       int totalWeight=0;
        for(Item item:items){
            totalWeight+=item.getWeight();
        }
        return totalWeight;
        //throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * TODO: מימוש calculateTotalValue
     * מחשב את הערך הכולל של כל הפריטים (לפי מחיר מכירה).
     * 
     * @param items רשימת הפריטים
     * @return הערך הכולל
     */
    public static int calculateTotalValue(ArrayList<Item> items) {
        // TODO: Implement this method
        int sum=0;
        for (Item item : items) {
            sum += item.getSellPrice();
        }
        return sum;
       // throw new UnsupportedOperationException("Not implemented yet");
    }
}
