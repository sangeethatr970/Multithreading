import java.util.LinkedList;
import java.util.Queue;

/**
 * Producer-Consumer Problem
 * Classic multithreading problem demonstrating thread coordination
 */
public class ProducerConsumerExample {
    
    private static final int CAPACITY = 5;
    private static Queue<Integer> buffer = new LinkedList<>();
    private static final Object lock = new Object();
    
    public static void main(String[] args) {
        System.out.println("=== Producer-Consumer Problem ===\n");
        
        Thread producer = new Thread(new Producer(), "Producer");
        Thread consumer = new Thread(new Consumer(), "Consumer");
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nProducer-Consumer example completed");
    }
    
    static class Producer implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                try {
                    produce(i);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        
        private void produce(int item) throws InterruptedException {
            synchronized (lock) {
                // Wait if buffer is full
                while (buffer.size() == CAPACITY) {
                    System.out.println("Buffer full! Producer waiting...");
                    lock.wait();
                }
                
                buffer.offer(item);
                System.out.println("Produced: " + item + " | Buffer size: " + buffer.size());
                
                // Notify consumer that item is available
                lock.notify();
            }
            
            Thread.sleep(500); // Simulate production time
        }
    }
    
    static class Consumer implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                try {
                    consume();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        
        private void consume() throws InterruptedException {
            synchronized (lock) {
                // Wait if buffer is empty
                while (buffer.isEmpty()) {
                    System.out.println("Buffer empty! Consumer waiting...");
                    lock.wait();
                }
                
                int item = buffer.poll();
                System.out.println("Consumed: " + item + " | Buffer size: " + buffer.size());
                
                // Notify producer that space is available
                lock.notify();
            }
            
            Thread.sleep(800); // Simulate consumption time
        }
    }
}

