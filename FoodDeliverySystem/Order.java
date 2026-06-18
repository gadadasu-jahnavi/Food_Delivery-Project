public class Order {

    private static int orderCounter = 1001;

    private int orderId;
    private double amount;

    public Order(double amount) {
        this.orderId = orderCounter++;
        this.amount = amount;
    }

    public void displayOrder() {

        System.out.println("\n======================");
        System.out.println("Order Placed Successfully");
        System.out.println("Order ID : " + orderId);
        System.out.println("Amount Paid : ₹" + amount);
        System.out.println("======================");
    }
}