
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {

        // Runnable task (does not return a value)
        Runnable task1 = () -> {
            System.out.println("Runnable task....");
        };

        // Callable task (returns a value)
        Callable<Integer> task2 = () -> {
            System.out.println("Callable task...");
            return 100 + 200;
        };

        // Creating ExecutorService with 2 threads
        ExecutorService executor =
            Executors.newFixedThreadPool(2);

        // execute() - Executes Runnable task
        executor.execute(task1);

        // submit() - Executes Callable task and returns Future
        Future<Integer> result = executor.submit(task2);

        // get() - Retrieves the result
        System.out.println("Callable result: " + result.get());

        // shutdown() - Stops accepting new tasks
        executor.shutdown();

    }
}
