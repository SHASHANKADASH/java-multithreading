package org.shashanka.synchronization;

public class LockingBasicExample {

    // This creates a dedicated lock object used for synchronization.
    private static final Object lock = new Object();
    public static int count = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread thread1 = new Thread(LockingBasicExample::counter1);
        Thread thread2 = new Thread(LockingBasicExample::counter1);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println(count);
    }

    // This logic inside the method is synchronized. Both threads cannot run parallelly
    // In the current logic this will always return 20000.
    private static void counter1() {
        synchronized (lock){
            for(int i=0;i<10000;i++) {
                count++;
            }
        }
    }

    // If this method is called instead, then most of the time it is not going to return 20000.
    // Because t can be executed parallelly by the threads
    private static void counter2() {
        for(int i=0;i<10000;i++) {
            count++;
        }
    }
}
