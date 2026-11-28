package Threading.LEC6;

import java.util.concurrent.CompletableFuture;

public class MainCompletable {

    

        static  void log(String msg){
            System.out.println(msg + " ->" + Thread.currentThread().getName());
        }

        static void sleep(int ms){

            try {
                Thread.sleep(ms);
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
    
    public static void main(String[] args)  throws Exception {
        
        CompletableFuture<String> cf1 = CompletableFuture.supplyAsync(() ->{sleep(500); log("SupplyAsync");return "java";})
        .thenApply(s ->{log("thenApply   "); return s.toUpperCase();});
     
        System.out.println("Result: " + cf1.get());

        System.out.println("---------------------");

        CompletableFuture<String> cf2 = CompletableFuture
           .supplyAsync(() -> {sleep(500); log("supplyAsync"); return "Java";})
           .thenApplyAsync(s ->{log("thenApplyAsync"); return s.toUpperCase();});

            System.out.println("Result: " + cf2.get());
         
    }
}
