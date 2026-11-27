package Threading.LEC6;

import java.util.concurrent.ArrayBlockingQueue;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class MainFuture {
    public static void main(String[] args) {
    //     ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(1, 1, 1, TimeUnit.HOURS, new ArrayBlockingQueue<>(10),Executors.defaultThreadFactory(),new ThreadPoolExecutor.AbortPolicy());

        
    // //new thread will be created and it will perform the task
    //     Future<?> futureObj = poolExecutor.submit(() ->{

    //         System.out.println("this is the task, which thread will execute");
    //     });

    //     //caller is checking the status of the thread it created;
    //     System.out.println(futureObj.isDone());

    //     poolExecutor.shutdown();



    //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++Example+++++++++++++++++++++++

    ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(1, 1, 1, TimeUnit.HOURS, new ArrayBlockingQueue<>(10),Executors.defaultThreadFactory(),new ThreadPoolExecutor.AbortPolicy());

    Future<?> futureObj = poolExecutor.submit  (() ->{

        try{
            Thread.sleep(7000);
            System.out.println("This is the task, which thread will execute");
        }catch(Exception e){
         // todo handle here
        }
    });

    System.out.println("is Done: " + futureObj.isDone());

    try {
        futureObj.get(2,TimeUnit.SECONDS);
    } catch(TimeoutException e) {
        // TODO: handle exception
        System.out.println("TimeoutException happened");
    }catch(Exception e){

    }

    try {
        futureObj.get();
    } catch (Exception e) {
        // TODO: handle exception
    }

    System.out.println("is done: " + futureObj.isDone());
    System.out.println("is Cancelled: " + futureObj.isCancelled());
    

    poolExecutor.shutdown();
    }
    
}
