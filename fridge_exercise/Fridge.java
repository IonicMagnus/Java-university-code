import java.util.ArrayList;
import java.util.List;

public class Fridge {
    // Attributes
    private List<String> foodItems;
    private int balance;

    // Constructor
    public Fridge(int initialBalance) {
        if (initialBalance < 1) {
            System.out.println("Error");
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
        this.foodItems = new ArrayList<>();
    }

    // Adding Items
    public void addFood(String item, int cost) {
        if (item == null || cost < 0 || balance < cost) {
            System.out.println("Error");
            return;
        }
        foodItems.add(item);
        balance -= cost;
        System.out.println("Item " + item + " has been added to fridge.");
    }

    // Removing Items
    public void getFood(String item) {
        if (item == null || !foodItems.contains(item)) {
            System.out.println("Error");
            return;
        }
        foodItems.remove(item);
        System.out.println("Item " + item + " has been removed from the fridge.");
    }

    // Status Check
    public void checkStatus() {
        if (foodItems.isEmpty()){
            System.out.println("(none)");
            return;
        }
        System.out.println("Food items:\n" + foodItems + "\nBalance: $" + this.balance);
    }
}