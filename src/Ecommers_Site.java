import java.util.Scanner;
import java.util.concurrent.ConcurrentLinkedQueue;
class order {

    private final String Order_id;
    private final String Customer_id;
    private final double amount;
    public order(String orderId, String customerId, double amount) {
        this.Order_id = orderId;
        this.Customer_id = customerId;
        this.amount = amount;
    }
    double getAmount(){
        return amount;
    }
    @Override
    public String toString(){
        return "Order ID: " + Order_id + " | Customer ID: " + Customer_id + " | Amount: ₹" + amount;
    }
}

class OrderprocessState {
    private final ConcurrentLinkedQueue<order> orders = new ConcurrentLinkedQueue<>();

    public void addOrder(order o){
        orders.add(o);
    }

    public double TotalSale(){
        double total = 0.0;
        for(order o : orders){
            total += o.getAmount();
        }
        return total;
    }

    public void ShowAllOrder(){
        if (orders.isEmpty()) {
            System.out.println("No orders have been placed yet!");
            return;
        }
        System.out.println("All the orders are below:");
        for(order o : orders){
            System.out.println("   ->   " + o);
        }
    }
}

public class Ecommers_Site {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderprocessState processor = new OrderprocessState();

        System.out.println("=====================================");
        System.out.println("Welcome to CarStar - Your Best Car Selling Site");
        System.out.println("=====================================");

        boolean running = true;

        while(running){
            System.out.println("\nChoose the following option:");
            System.out.println("1. To place your order");
            System.out.println("2. View total sales");
            System.out.println("3. View all orders");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try{
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e){
                System.out.println("Invalid choice! Please enter a valid number.");
                continue;
            }

            switch (choice){
                case 1 -> {
                    System.out.print("Enter Customer Name: ");
                    String customer = sc.nextLine();
                    System.out.print("Customer ID (from email): ");
                    String id = sc.nextLine();
                    System.out.print("Enter Order ID: ");
                    String orderId = sc.nextLine();
                    double amount = (Math.random() * 90000) + 10000;
                    order newOrder = new order(orderId, id, amount);
                    processor.addOrder(newOrder);
                    System.out.println("Order placed successfully for " + customer + "!");
                }
                case 2 -> {
                    double total = processor.TotalSale();
                    System.out.println("Total Sale Amount: ₹" + total);
                }
                case 3 -> processor.ShowAllOrder();
                case 4 -> {
                    System.out.println("Thank you for visiting CarStar. Have a great day!");
                    running = false;
                }
                default -> System.out.println("Please enter a valid choice (1–4).");
            }
        }
        sc.close();
    }
}
