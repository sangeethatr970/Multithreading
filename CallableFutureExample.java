import java.util.concurrent.*;

/**
 * Callable and Future Example
 * Demonstrates how to return values from threads using Callable and Future
 */
public class CallableFutureExample {
    
    public static void main(String[] args) {
        System.out.println("=== Callable and Future Examples ===\n");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Example 1: Single Future
        System.out.println("1. Single Future Task:");
        Future<Integer> future1 = executor.submit(new FactorialTask(5));
        
        try {
            System.out.println("Calculating factorial of 5...");
            Integer result = future1.get(); // Blocks until result is available
            System.out.println("Result: " + result);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        // Example 2: Multiple Futures
        System.out.println("\n2. Multiple Future Tasks:");
        Future<Integer> future2 = executor.submit(new SumTask(1, 100));
        Future<Integer> future3 = executor.submit(new SumTask(101, 200));
        Future<Integer> future4 = executor.submit(new SumTask(201, 300));
        
        try {
            System.out.println("Calculating sums in parallel...");
            int sum1 = future2.get();
            int sum2 = future3.get();
            int sum3 = future4.get();
            int total = sum1 + sum2 + sum3;
            
            System.out.println("Sum 1-100: " + sum1);
            System.out.println("Sum 101-200: " + sum2);
            System.out.println("Sum 201-300: " + sum3);
            System.out.println("Total: " + total);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        // Example 3: Future with timeout
        System.out.println("\n3. Future with Timeout:");
        Future<String> future5 = executor.submit(new LongRunningTask());
        
        try {
            System.out.println("Waiting for result with 2 second timeout...");
            String result = future5.get(2, TimeUnit.SECONDS);
            System.out.println("Result: " + result);
        } catch (TimeoutException e) {
            System.out.println("Task timed out!");
            future5.cancel(true);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    // Callable that calculates factorial
    static class FactorialTask implements Callable<Integer> {
        private int n;
        
        public FactorialTask(int n) {
            this.n = n;
        }
        
        @Override
        public Integer call() throws Exception {
            System.out.println(Thread.currentThread().getName() + 
                " calculating factorial of " + n);
            Thread.sleep(1000); // Simulate computation time
            int result = 1;
            for (int i = 2; i <= n; i++) {
                result *= i;
            }
            return result;
        }
    }
    
    // Callable that calculates sum
    static class SumTask implements Callable<Integer> {
        private int start, end;
        
        public SumTask(int start, int end) {
            this.start = start;
            this.end = end;
        }
        
        @Override
        public Integer call() throws Exception {
            System.out.println(Thread.currentThread().getName() + 
                " calculating sum from " + start + " to " + end);
            Thread.sleep(500);
            int sum = 0;
            for (int i = start; i <= end; i++) {
                sum += i;
            }
            return sum;
        }
    }
    
    // Callable that takes a long time
    static class LongRunningTask implements Callable<String> {
        @Override
        public String call() throws Exception {
            System.out.println(Thread.currentThread().getName() + 
                " running long task...");
            Thread.sleep(5000); // 5 seconds
            return "Task completed";
        }
    }
}

