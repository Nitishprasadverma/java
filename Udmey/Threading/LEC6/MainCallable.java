package Threading.LEC6;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class MainCallable {
    public static void main(String[] args) {
       ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(3, 3, 1, TimeUnit.HOURS, new ArrayBlockingQueue<>(10),Executors.defaultThreadFactory(),new ThreadPoolExecutor.AbortPolicy());

       //userCase1

       Future<?>  futureObject1 = poolExecutor.submit(() ->{
        System.out.println("Task1 with Runnable");
       });

       try {
        Object object = futureObject1.get();
        System.out.println(object == null);
       } catch (Exception e) {
        // TODO: handle exception
       }

       //UseCase2

       List<Integer> output = new ArrayList<>();

       Future<List<Integer>> futureObject2 = poolExecutor.submit(() ->{
        output.add(100);
        System.out.println("Task2 with Runnable and Return object");
       },output);

       try {
        List<Integer> outputFromFutureObject2 = futureObject2.get();
        System.out.println(outputFromFutureObject2.get(0));
       } catch (Exception e) {
        // TODO: handle exception
       }

       //UseCase-3
       Future<List<Integer>> futureObject3 = poolExecutor.submit(() ->{
        System.out.println("Task3 with collable");
        List<Integer> listObj = new ArrayList<>();
        listObj.add(200);
        return listObj;
       });

       try {
        List<Integer> outputFromFutureObject3 = futureObject3.get();
        System.out.println(outputFromFutureObject3.get(0));
       } catch (Exception e) {
        // TODO: handle exception
       }

       poolExecutor.shutdown();
    }
}
