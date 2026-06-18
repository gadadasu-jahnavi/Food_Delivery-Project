import java.util.ArrayList;

public class Cart {

    private ArrayList<FoodItem> items = new ArrayList<>();

    public void addItem(FoodItem item) {
        items.add(item);
        System.out.println(item.getName() + " added to cart.");
    }

    public void viewCart() {

        if(items.isEmpty()) {
            System.out.println("Cart is Empty!");
            return;
        }

        double total = 0;

        System.out.println("\n------ CART ------");

        for(FoodItem item : items) {
            item.display();
            total += item.getPrice();
        }

        System.out.println("------------------");
        System.out.println("Total Bill : ₹" + total);
    }

    public double getTotal() {

        double total = 0;

        for(FoodItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    public void clearCart() {
        items.clear();
    }

    public ArrayList<FoodItem> getItems() {
        return items;
    }
}