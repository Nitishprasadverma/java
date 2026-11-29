package Threading.LEC6;


import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Ecommerce {

    static  void sleep(int ms){
        try {
            Thread.sleep(ms);
        } catch (Exception e) {
            
        }
    }
    public static void main(String[] args) {
        
        ExecutorService executor = Executors.newFixedThreadPool(3);

        CompletableFuture<String> user = CompletableFuture.supplyAsync(() ->{
            sleep(1000);
            return "Rahul";
        },executor);

        CompletableFuture<String> products = CompletableFuture.supplyAsync(() ->{
            sleep(2000);
            return "Laptop, Phone";
        },executor);

        CompletableFuture<String> offers = CompletableFuture.supplyAsync(() ->{
            sleep(1500);
            return "20% OFF";
        },executor);

        CompletableFuture<Void> all  = CompletableFuture.allOf(user,products,offers);

        String useri = "";
        String product = "";
        String offer = "";

        try {
            useri = user.get();
            product = products.get();
            offer = offers.get();
        } catch (Exception e) {
           
        }
        System.out.println("User: " + useri);
        System.out.println("Products: " + product);
        System.out.println("Offers: " + offer);

        System.out.println(all);
        executor.shutdown();
    }
}
