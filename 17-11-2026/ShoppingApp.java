
interface Welcome {
    void display();
}

interface GST {
    double calculate(double price);
}

interface Bill {
    double calculate(double price, int quantity);
}

interface Discount {
    double calculate(double amount);
}

interface FinalAmount {
    double calculate(double amount);
}

public class ShoppingApp {
    public static void main(String[] args) {

        // 1. Welcome message (No parameters)
        Welcome w = () -> System.out.println("Welcome to Shopping Application!");

        // 2. Calculate 18% GST (One parameter)
        GST g = price -> price * 0.18;

        // 3. Calculate total bill (Multiple parameters)
        Bill b = (price, quantity) -> price * quantity;

        // 4. Calculate 10% discount (Single expression)
        Discount d = amount -> amount * 0.10;

        // 5. Calculate final amount (Multiple statements)
        FinalAmount f = amount -> {
            double discount = amount * 0.10;
            double total = amount - discount;
            return total;
        };

        double price = 1000;
        int quantity = 2;

        w.display();

        System.out.println("GST: " + g.calculate(price));

        double totalBill = b.calculate(price, quantity);
        System.out.println("Total Bill: " + totalBill);

        System.out.println("10% Discount: " + d.calculate(totalBill));

        System.out.println("Final Payable Amount: " +
                           f.calculate(totalBill));
    }
}
