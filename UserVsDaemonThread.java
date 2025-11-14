/**
 * User Threads vs Daemon Threads
 * Demonstrates the difference between user threads and daemon threads
 */
public class UserVsDaemonThread {
    
    public static void main(String[] args) {
        System.out.println("=== User Threads vs Daemon Threads ===\n");
        
        // Create a user thread (default)
        Thread userThread = new Thread(() -> {
            System.out.println("User Thread started");
            try {
                for (int i = 1; i <= 10; i++) {
                    System.out.println("User Thread - Count: " + i);
                    Thread.sleep(1000);
                }
                System.out.println("User Thread completed");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "UserThread");
        
        // Create a daemon thread
        Thread daemonThread = new Thread(() -> {
            System.out.println("Daemon Thread started");
            try {
                for (int i = 1; i <= 20; i++) {
                    System.out.println("Daemon Thread - Count: " + i);
                    Thread.sleep(500);
                }
                System.out.println("Daemon Thread completed");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "DaemonThread");
        
        // Set thread as daemon (must be done before starting)
        daemonThread.setDaemon(true);
        
        System.out.println("User Thread is daemon: " + userThread.isDaemon());
        System.out.println("Daemon Thread is daemon: " + daemonThread.isDaemon());
        System.out.println();
        
        // Start both threads
        userThread.start();
        daemonThread.start();
        
        // Main thread will wait for user thread to complete
        // When user thread completes, JVM will terminate daemon thread
        // even if it hasn't finished (notice daemon won't reach 20)
        try {
            userThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nMain thread ending. Daemon thread will be terminated.");
    }
}

