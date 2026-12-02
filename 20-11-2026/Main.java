public class Main {
      public static void main(String[] args) throws Exception {
        Thread t1=new Thread(()->{
            System.out.println("order is placed");
        });
        
        Thread t2=new Thread(()->{
            System.out.println("order confirmed by restaurent");
        });

        Thread t3=new Thread(()->{
            System.out.println("food is served");
        });

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("food is completed");
      }
}
