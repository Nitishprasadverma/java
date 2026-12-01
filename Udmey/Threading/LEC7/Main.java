package Threading.LEC7;

// public class Main {
//     class ComputeSumTask extends RecursiveTask<Integer> {
//         int start;
//         int end;
//         ComputeSumTask(int start, int end){
//             this.start = start;
//             this.end = end;
//         }

//         @Override 
//         protected  Integer compute(){
//             if(end - start <= 4){
//                 int totalSum  =0;
//                 for(int i  = start; i <= end; i++){
//                     totalSum += i;
//                 }
//                 return totalSum;
//             }else{

//             }
//         }
//     }
// }

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {
        ForkJoinPool pool = new ForkJoinPool(4);   // 4 worker threads

        Future<Integer> future = pool.submit(new ComputeSumTask(0, 100));
        System.out.println("Total Sum: " + future.get());

        pool.shutdown();
    }
}

class ComputeSumTask extends RecursiveTask<Integer> {

    private final int start;
    private final int end;

    ComputeSumTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (end - start <= 4) {
            int sum = 0;
            for (int i = start; i <= end; i++) {
                sum += i;
            }
            System.out.println("Computing " + start + " to " + end
                    + " -> " + Thread.currentThread().getName());
            return sum;
        } else {
            int mid = (start + end) / 2;
            ComputeSumTask left = new ComputeSumTask(start, mid);
            ComputeSumTask right = new ComputeSumTask(mid + 1, end);

            // invokeAll(left, right);          // dono fork + join

            // return left.join() + right.join();

            left.fork();
            right.fork();

            //Combine the results of subtasks
            int leftResult = left.join();
            int rightResult = right.join();

            return leftResult + rightResult;
        }
    }
}