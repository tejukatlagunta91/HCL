
import java.util.concurrent.CompletableFuture;

public class Main {
    public static void main(String[] args) {

        // 1. Fetch food price
        CompletableFuture<Integer> foodprice =
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Call food price");
                return 500;
            });

        // 2. Add 5% GST using thenApply()
        CompletableFuture<Double> finalprice =
            foodprice.thenApply(price -> {
                return price + (price * 5 / 100.0);
            });

        // 3. Fetch delivery charges
        CompletableFuture<Double> delivery =
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Delivery charges are added");
                return 50.0;
            });

        // 4. Combine food price and delivery charges
        CompletableFuture<Double> totalprice =
            finalprice.thenCombine(delivery, (food, charge) -> {
                return food + charge;
            });

            
        // Implement yersterday task thenRun() and thenCompose()
        // 5. thenCompose(): Apply another asynchronous operation
        CompletableFuture<String> bill =
            totalprice.thenCompose(total ->
                CompletableFuture.supplyAsync(() -> {
                    return "Your final bill is Rs. " + total;
                })
            );

        // 6. thenRun(): Execute an action after bill generation
        CompletableFuture<Void> display =
            bill.thenRun(() -> {
                System.out.println("Bill generation completed!");
            });

        // Print bill and wait for all chained operations
        System.out.println(bill.join());
        display.join();
    }
}
