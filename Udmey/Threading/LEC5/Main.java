package Threading.LEC5;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {
    
    public static void main(String[] args) {
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(2, 5, 1, TimeUnit.HOURS, new ArrayBlockingQueue<>(10), new CustomThreadFactor(),new CustomRejectHandler());

        poolExecutor.allowCoreThreadTimeOut(true);

        for(int i = 0; i < 25; i++){
            poolExecutor.submit(() ->{
                try {
                    Thread.sleep(5000);
                    System.out.println("Thread name:" + Thread.currentThread().getName());
                } catch (Exception e) {
                    // TODO: handle exception
                }
            });

        }

        poolExecutor.shutdown();
    }
}

class CustomRejectHandler implements  RejectedExecutionHandler{
    @Override 
    public  void rejectedExecution(Runnable r, ThreadPoolExecutor executor){
        System.out.println("Task denied: " + r.toString());
    }
}

class CustomThreadFactor implements  ThreadFactory{
    @Override 
    public  Thread newThread(Runnable r){
        Thread th = new Thread(r);
        return th;
    }
}
