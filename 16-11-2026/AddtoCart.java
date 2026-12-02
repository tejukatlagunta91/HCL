import java.util.*;
import java.util.function.*;
public class AddtoCart{
   public static void main(String[] args){
    String cname="Tejasri";
    double price=9000;
    int age= 20;
    // Age verification
    Predicate<Integer> eligible=a->a>18;
    Function<Double, Double> discount=p->p-0.10*p;
    //Accept the data
    Consumer<String> confirm=name-> System.out.println("Order placed by: ");
    //Order id
    Supplier<Integer> orderId=()->new Random().nextInt(900)+1000;
    //print
    if(eligible.test(age)){
        double Fprice=discount.apply(price);
        confirm.accept(cname);
        System.out.println("orderId: "+orderId.get());
        System.out.println("Final price: "+Fprice);

    }
    Consumer<String> print=System.out::println;
    print.accept("Thankyou for shopping!");

   } 
};