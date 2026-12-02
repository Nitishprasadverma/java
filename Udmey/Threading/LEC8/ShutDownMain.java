package Threading.LEC8;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ShutDownMain {

    public static void main(String[] args) {


        //Scenario-1 Task submission after Shutdown

        // ExecutorService poolExecutorObj = Executors.newFixedThreadPool(5);

        // poolExecutorObj.shutdown();

        // poolExecutorObj.submit(() ->{
        //     System.out.println("Thread going to start its work");
        // });



        //+++++++++++++++++++++++++++++++++++++++++Shutdown do not impact the already submitted task.



        // ExecutorService poolExecutorObj = Executors.newFixedThreadPool(5);

        // poolExecutorObj.submit(() ->{
        //     try {
        //         Thread.sleep(5000);
        //     } catch (Exception e) {
        //         // TODO: handle exception
        //     }
        //     System.out.println("new task");
        // });

        // poolExecutorObj.shutdown();
        // System.out.println("Main thread unblocked and finished processing");



        //Scenario 3:++++++++++++++++++++++Usage of 'awaitTermination'

        // ExecutorService poolExecutorObj = Executors.newFixedThreadPool(5);

        // poolExecutorObj.submit(() ->{
        //     try {
        //         Thread.sleep(6000);
        //     } catch (Exception e) {
                
        //     }
        //     System.out.println("new task");
        // });

        // poolExecutorObj.shutdown();

        // try {
        //     boolean isExecutorTerminated = poolExecutorObj.awaitTermination(3, TimeUnit.SECONDS);
        //     System.out.println("Main thread,  isExecutorTerminatd " + isExecutorTerminated);
        // } catch (Exception e) {
            
        // }

         ScheduledExecutorService scheduledExecutorObj = new ScheduledThreadPoolExecutor(15);

         Future<?> scheduledObj = scheduledExecutorObj.scheduleAtFixedRate(() ->{
            System.out.println("task going to start by :" + Thread.currentThread().getName());
            try {
                Thread.sleep(10000);
            } catch (Exception e) {
                
            }
            System.out.println("New task");
         },5,5,TimeUnit.SECONDS);

         try {
            Thread.sleep(20000);
         } catch (InterruptedException e) {
           
            e.printStackTrace();
         }
         scheduledObj.cancel(true);
    }
    
}
