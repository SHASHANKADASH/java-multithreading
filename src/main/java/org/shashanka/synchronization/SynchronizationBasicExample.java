package org.shashanka.synchronization;

public class SynchronizationBasicExample {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(SynchronizationBasicExample::display);
        thread.start();
        Thread thread1 = new Thread(SynchronizationBasicExample::display);
        thread1.start();
        Thread.sleep(1000); // This will give that thread1 is blocked
        System.out.println(thread1.getState());
    }

    // Try removing synchronized to understand its behavior
    // Without synchronized both thread will start waiting almost together.
    // This is because both threads are free to obtain locks
    public static synchronized void display() {
        try {
            Thread.sleep(5000);
            System.out.println("Hello from sync method");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
