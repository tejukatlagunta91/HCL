
import java.util.*;
import java.util.stream.*;

class Order {
    int orderId;
    String customerName;
    String product;
    String category;
    double amount;
    String status;
    String city;

    Order(int orderId, String customerName, String product,
          String category, double amount, String status, String city) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.city = city;
    }

    public String toString() {
        return orderId + " " + customerName + " " +
               product + " " + category + " " +
               amount + " " + status + " " + city;
    }
}

public class Ecommerce {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(101, "Ram", "Laptop", "Electronics", 50000, "Delivered", "Hyderabad"),
            new Order(102, "Sita", "Phone", "Electronics", 20000, "Pending", "Chennai"),
            new Order(103, "John", "Shoes", "Fashion", 3000, "Delivered", "Hyderabad"),
            new Order(104, "Ravi", "Watch", "Fashion", 5000, "Shipped", "Bangalore"),
            new Order(105, "Priya", "Book", "Books", 1000, "Pending", "Chennai")
        );

        // 1. Filter orders based on amount and status
        System.out.println("Orders with amount > 3000 and Delivered:");
        orders.stream()
              .filter(o -> o.amount > 3000 && o.status.equals("Delivered"))
              .forEach(System.out::println);

        // 2. Sort orders by amount
        System.out.println("\nOrders sorted by amount:");
        orders.stream()
              .sorted(Comparator.comparingDouble(o -> o.amount))
              .forEach(System.out::println);

        // 3. Find highest and lowest order amounts
        double highest = orders.stream()
                .mapToDouble(o -> o.amount)
                .max().getAsDouble();

        double lowest = orders.stream()
                .mapToDouble(o -> o.amount)
                .min().getAsDouble();

        System.out.println("\nHighest Amount: " + highest);
        System.out.println("Lowest Amount: " + lowest);

        // 4. Calculate total sales
        double totalSales = orders.stream()
                .mapToDouble(o -> o.amount)
                .sum();

        System.out.println("\nTotal Sales: " + totalSales);

        // 5. Count number of orders
        long count = orders.stream().count();

        System.out.println("\nNumber of Orders: " + count);

        // 6. Group orders by category
        System.out.println("\nOrders grouped by Category:");
        Map<String, List<Order>> categoryGroup =
                orders.stream().collect(
                    Collectors.groupingBy(o -> o.category));

        categoryGroup.forEach((k, v) ->
                System.out.println(k + " : " + v));

        // Group orders by city
        System.out.println("\nOrders grouped by City:");
        Map<String, List<Order>> cityGroup =
                orders.stream().collect(
                    Collectors.groupingBy(o -> o.city));

        cityGroup.forEach((k, v) ->
                System.out.println(k + " : " + v));

        // 7. Calculate average order amount
        double average = orders.stream()
                .mapToDouble(o -> o.amount)
                .average().getAsDouble();

        System.out.println("\nAverage Order Amount: " + average);
    }
}
