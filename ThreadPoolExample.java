import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Thread Pool Examples
 * Demonstrates different types of thread pools using ExecutorService
 */
public class ThreadPoolExample {
    
    public static void main(String[] args) {
        System.out.println("=== Thread Pool Examples ===\n");
        
        // 1. Fixed Thread Pool
        System.out.println("1. Fixed Thread Pool (5 threads):");
        ExecutorService fixedPool = Executors.newFixedThreadPool(5);
        for (int i = 1; i <= 10; i++) {
            final int taskId = i;
            fixedPool.submit(() -> {
                System.out.println("Task " + taskId + " executed by " + 
                    Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }
        shutdownPool(fixedPool, "Fixed Thread Pool");
        
        // 2. Cached Thread Pool
        System.out.println("\n2. Cached Thread Pool (creates threads as needed):");
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        for (int i = 1; i <= 10; i++) {
            final int taskId = i;
            cachedPool.submit(() -> {
                System.out.println("Task " + taskId + " executed by " + 
                    Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }
        shutdownPool(cachedPool, "Cached Thread Pool");
        
        // 3. Single Thread Executor
        System.out.println("\n3. Single Thread Executor (sequential execution):");
        ExecutorService singleThread = Executors.newSingleThreadExecutor();
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            singleThread.submit(() -> {
                System.out.println("Task " + taskId + " executed by " + 
                    Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }
        shutdownPool(singleThread, "Single Thread Executor");
        
        // 4. Scheduled Thread Pool
        System.out.println("\n4. Scheduled Thread Pool (for delayed/periodic tasks):");
        java.util.concurrent.ScheduledExecutorService scheduledPool = 
            Executors.newScheduledThreadPool(3);
        
        System.out.println("Scheduling tasks with delays...");
        scheduledPool.schedule(() -> {
            System.out.println("Task executed after 2 seconds delay");
        }, 2, TimeUnit.SECONDS);
        
        scheduledPool.scheduleAtFixedRate(() -> {
            System.out.println("Periodic task executed");
        }, 1, 2, TimeUnit.SECONDS);
        
        try {
            Thread.sleep(8000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        scheduledPool.shutdown();
        try {
            scheduledPool.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Scheduled Thread Pool shutdown complete");
    }
    
    private static void shutdownPool(ExecutorService pool, String poolName) {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
            System.out.println(poolName + " shutdown complete");
        } catch (InterruptedException e) {
            pool.shutdownNow();
            e.printStackTrace();
        }
    }
}

