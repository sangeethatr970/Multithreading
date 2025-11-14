/**
 * Basic Thread Example
 * Demonstrates three ways to create and start threads in Java
 */
public class BasicThreadExample {
    
    public static void main(String[] args) {
        System.out.println("=== Basic Thread Creation Examples ===\n");
        
        // Method 1: Extending Thread class
        System.out.println("1. Extending Thread class:");
        MyThread thread1 = new MyThread("Thread-1");
        thread1.start();
        
        // Method 2: Implementing Runnable interface
        System.out.println("\n2. Implementing Runnable interface:");
        Thread thread2 = new Thread(new MyRunnable(), "Thread-2");
        thread2.start();
        
        // Method 3: Using Lambda expression (Java 8+)
        System.out.println("\n3. Using Lambda expression:");
        Thread thread3 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + 
                    " - Count: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Thread-3");
        thread3.start();
        
        // Wait for threads to complete
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nAll threads completed!");
    }
}

// Method 1: Extending Thread class
class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " - Count: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Method 2: Implementing Runnable interface
class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + 
                " - Count: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

