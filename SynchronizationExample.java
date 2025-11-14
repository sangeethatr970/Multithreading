/**
 * Thread Synchronization
 * Demonstrates synchronization to prevent race conditions
 */
public class SynchronizationExample {
    
    private static int counter = 0;
    private static final Object lock = new Object();
    
    public static void main(String[] args) {
        System.out.println("=== Thread Synchronization Examples ===\n");
        
        // Example 1: Without synchronization (race condition)
        System.out.println("1. Without Synchronization (Race Condition):");
        counter = 0;
        Thread t1 = new Thread(new UnsynchronizedCounter(), "Thread-1");
        Thread t2 = new Thread(new UnsynchronizedCounter(), "Thread-2");
        
        t1.start();
        t2.start();
        
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Final counter value (should be 20000): " + counter);
        System.out.println("Note: Value may be incorrect due to race condition\n");
        
        // Example 2: With synchronized method
        System.out.println("2. With Synchronized Method:");
        counter = 0;
        SynchronizedCounter syncCounter = new SynchronizedCounter();
        Thread t3 = new Thread(syncCounter, "Thread-3");
        Thread t4 = new Thread(syncCounter, "Thread-4");
        
        t3.start();
        t4.start();
        
        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Final counter value (should be 20000): " + counter);
        System.out.println("Note: Value is correct due to synchronization\n");
        
        // Example 3: With synchronized block
        System.out.println("3. With Synchronized Block:");
        counter = 0;
        Thread t5 = new Thread(new BlockSynchronizedCounter(), "Thread-5");
        Thread t6 = new Thread(new BlockSynchronizedCounter(), "Thread-6");
        
        t5.start();
        t6.start();
        
        try {
            t5.join();
            t6.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Final counter value (should be 20000): " + counter);
    }
    
    // Without synchronization - causes race condition
    static class UnsynchronizedCounter implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 10000; i++) {
                counter++; // Not thread-safe
            }
        }
    }
    
    // With synchronized method
    static class SynchronizedCounter implements Runnable {
        @Override
        public synchronized void run() {
            for (int i = 0; i < 10000; i++) {
                counter++; // Thread-safe
            }
        }
    }
    
    // With synchronized block
    static class BlockSynchronizedCounter implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 10000; i++) {
                synchronized (lock) {
                    counter++; // Thread-safe
                }
            }
        }
    }
}

