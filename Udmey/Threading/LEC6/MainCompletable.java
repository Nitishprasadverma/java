package Threading.LEC6;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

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
        
        //Thenapply vs thenApplyAsync++++++++++++++++++++++++++++++++++++++++++++
//         CompletableFuture<String> cf1 = CompletableFuture.supplyAsync(() ->{sleep(500); log("SupplyAsync");return "java";})
//         .thenApply(s ->{log("thenApply   "); return s.toUpperCase();});
     
//         System.out.println("Result: " + cf1.get());

//         System.out.println("---------------------");

//         CompletableFuture<String> cf2 = CompletableFuture
//            .supplyAsync(() -> {sleep(500); log("supplyAsync"); return "Java";})
//            .thenApplyAsync(s ->{log("thenApplyAsync"); return s.toUpperCase();});

//             System.out.println("Result: " + cf2.get());

//    //+++++++++++Already completed future+++++++++++++++++++

//    CompletableFuture<String> done = CompletableFuture.completedFuture("Java");

//    done.thenApply(s ->{log("thenApply    "); return s;});

//    done.thenApplyAsync(s ->{log("thenApplyAsync"); return s;});
   
   
//    //+++++++++++++thenAccept vs thenAcceptAsync
//    System.out.println("++++++++++++++++ thenAccept vs thenAcceptAsync+++++++++");
//    CompletableFuture<Void> a1 = CompletableFuture
//        .supplyAsync(() ->{sleep(500); log("supplyAsync"); return "Order-101";})
//        .thenAccept(r -> log("thenAccept      printing" + r));
//     a1.get();

//     System.out.println("-------------------");

//     CompletableFuture<Void> a2 = CompletableFuture
//          .supplyAsync(() -> {sleep(500); log("supplyAsync"); return "Order-101";})
//          .thenAcceptAsync(r ->log("thenAcceptAsync printing " + r) );
//     a2.get();


    //+++++++thenCompose VS thenComposeAsync++++++++++++++

    // CompletableFuture<String> c1 = CompletableFuture.supplyAsync(() ->{sleep(500); log("getUser"); return "User123";}).thenCompose(user ->{
    //     log("thenCompose function ");
    //     return CompletableFuture.supplyAsync(() ->{

    //         log("getOrders (inner)");
    //         return "Orders of " + user;
    //     });
    // });

    // System.out.println("Result: " + c1.get());

    // System.out.println("----------------");

    // CompletableFuture<String> c2 = CompletableFuture.supplyAsync(() -> {sleep(500); log("getUser"); return "User123";})
    // .thenComposeAsync(user ->{
    //     log("thenComposerAsync function");

    //     return CompletableFuture.supplyAsync(() ->{
    //         log("getOrders (inner)");
    //         return "Orders of" + user;
    //     });
    // });

    // System.out.println("Result: " + c2.get());

    // +++++++++++++++++++++thenCombine VS thenCombineAsync++++++++++++++++++++

    CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() ->{
        sleep(1000); log("price ready"); return 100;
    });

    CompletableFuture<Integer> tax = CompletableFuture.supplyAsync(() ->{
        sleep(2000);log("tax ready  "); return  18;
    });

    CompletableFuture<Integer> total1 = price.thenCombine(tax, (p,t) ->{
        log("thenCombine     sum");
        return p + t;
    });

    System.out.println("Total: " + total1.get());

    System.out.println("---------------------");

    CompletableFuture<Integer> price2 = CompletableFuture.supplyAsync(() -> {
    sleep(1000); log("price ready"); return 100;
});
CompletableFuture<Integer> tax2 = CompletableFuture.supplyAsync(() -> {
    sleep(2000); log("tax ready  "); return 18;
});

CompletableFuture<Integer> total2 = price2.thenCombineAsync(tax2, (p, t) -> {
    log("thenCombineAsync sum");
    return p + t;
});
System.out.println("Total: " + total2.get());
    }
}
