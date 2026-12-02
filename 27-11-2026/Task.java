

import java.util.concurrent.*;

// Employee class
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Salary: " + salary;
    }
}

public class Task {
    public static void main(String[] args) {

        // 1. runAsync()
        CompletableFuture<Void> saveEmployee =
            CompletableFuture.runAsync(() -> {
                System.out.println("Saving employee details...");
            });

        // 2. supplyAsync()
        CompletableFuture<Employee> employee =
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Fetching employee...");
                return new Employee(101, "Tejasri", 50000);
            });

        // 3. thenApply()
        CompletableFuture<Double> salary =
            employee.thenApply(emp -> {
                System.out.println("Calculating salary...");
                return emp.salary + 5000;
            });

        // 4. thenAccept()
        CompletableFuture<Void> display =
            employee.thenAccept(emp -> {
                System.out.println("Employee: " + emp);
            });

        // 5. thenCompose()
        CompletableFuture<String> department =
            employee.thenCompose(emp ->
                CompletableFuture.supplyAsync(() ->
                    "Employee " + emp.name +
                    " belongs to IT department"
                )
            );

        // 6. thenCombine()
        CompletableFuture<Double> bonus =
            CompletableFuture.supplyAsync(() -> 10000.0);

        CompletableFuture<Double> totalSalary =
            salary.thenCombine(bonus, (s, b) -> s + b);

        // 7. exceptionally()
        CompletableFuture<Double> finalSalary =
            totalSalary.exceptionally(ex -> {
                System.out.println("Error: " + ex.getMessage());
                return 0.0;
            });

        // 8. thenRun()
        CompletableFuture<Void> completed =
            finalSalary.thenRun(() -> {
                System.out.println("Employee processing completed!");
            });

        // Get results and wait for tasks
        System.out.println("Updated Salary: " + finalSalary.join());
        System.out.println(department.join());

        saveEmployee.join();
        display.join();
        completed.join();
    }
}
