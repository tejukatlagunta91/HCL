
import java.util.concurrent.CompletableFuture;

public class exceptions {

    // Method declaring an exception using throws
    static int divide(int a, int b) throws Exception {

        if (b == 0) {
            throw new RuntimeException("Cannot divide by zero");
        }

        return a / b;
    }

    public static void main(String[] args) {

        CompletableFuture<Integer> result =
            CompletableFuture.supplyAsync(() -> {

                try {
                    System.out.println("Division started...");

                    return divide(10, 0);

                }
                catch (Exception e) {
                    throw new RuntimeException(e);
                }

            })

            // Handles the exception
            .exceptionally(ex -> {
                System.out.println("Exception occurred: "
                    + ex.getMessage());

                return -1;
            });

        System.out.println("Result: " + result.join());
    }
}
