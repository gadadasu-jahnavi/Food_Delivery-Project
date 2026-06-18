import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   FOOD DELIVERY SYSTEM");
        System.out.println("================================");

        System.out.print("Enter Customer Name : ");
        String customerName = sc.nextLine();

        Customer customer = new Customer(customerName);

        ArrayList<FoodItem> menu = new ArrayList<>();

        menu.add(new FoodItem(1,"Burger",120));
        menu.add(new FoodItem(2,"Pizza",250));
        menu.add(new FoodItem(3,"Biryani",180));
        menu.add(new FoodItem(4,"Pasta",150));
        menu.add(new FoodItem(5,"French Fries",90));
        menu.add(new FoodItem(6,"Cold Drink",50));

        while(true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. View Food Menu");
            System.out.println("2. Add Food");
            System.out.println("3. View Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.println("\nFood Menu");

                    for(FoodItem item : menu) {
                        item.display();
                    }

                    break;

                case 2:

                    System.out.println("\nAvailable Foods");

                    for(FoodItem item : menu) {
                        item.display();
                    }

                    System.out.print("Enter Food ID : ");
                    int id = sc.nextInt();

                    boolean found = false;

                    for(FoodItem item : menu) {

                        if(item.getId() == id) {

                            customer.getCart().addItem(item);

                            found = true;
                            break;
                        }
                    }

                    if(!found) {
                        System.out.println("Food Item Not Found!");
                    }

                    break;

                case 3:

                    customer.getCart().viewCart();
                    break;

                case 4:

                    double total =
                            customer.getCart().getTotal();

                    if(total == 0) {

                        System.out.println("Cart Empty!");
                    }
                    else {

                        Order order =
                                new Order(total);

                        order.displayOrder();

                        customer.getCart().clearCart();
                    }

                    break;

                case 5:

                    System.out.println(
                            "Thank You For Using Our Service!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}