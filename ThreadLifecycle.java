/**
 * Thread Lifecycle States
 * Demonstrates different states a thread can be in during its lifecycle
 */
public class ThreadLifecycle {
    
    public static void main(String[] args) {
        System.out.println("=== Thread Lifecycle States ===\n");
        
        Thread thread = new Thread(() -> {
            System.out.println("Thread is running...");
            try {
                Thread.sleep(2000);
                synchronized (ThreadLifecycle.class) {
                    System.out.println("Thread acquired lock");
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread completed");
        }, "LifecycleThread");
        
        // State 1: NEW - Thread created but not started
        System.out.println("1. State after creation: " + thread.getState());
        System.out.println("   Is alive: " + thread.isAlive());
        
        // Start the thread
        thread.start();
        
        // State 2: RUNNABLE - Thread is executing
        System.out.println("\n2. State after start: " + thread.getState());
        System.out.println("   Is alive: " + thread.isAlive());
        
        // Give thread time to run
        try {
            Thread.sleep(100);
            System.out.println("\n3. State while running: " + thread.getState());
            
            // Wait for thread to complete
            thread.join();
            
            // State 3: TERMINATED - Thread has completed
            System.out.println("\n4. State after completion: " + thread.getState());
            System.out.println("   Is alive: " + thread.isAlive());
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n=== All Thread States ===");
        System.out.println("NEW - Thread created but not started");
        System.out.println("RUNNABLE - Thread is executing");
        System.out.println("BLOCKED - Thread waiting for monitor lock");
        System.out.println("WAITING - Thread waiting indefinitely");
        System.out.println("TIMED_WAITING - Thread waiting for specified time");
        System.out.println("TERMINATED - Thread has completed execution");
    }
}

