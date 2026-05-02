package org.shashanka.threadstates;

public class Thread1 extends Thread {
    @Override
    public void run() {
        try {
            Thread.sleep(500);
            synchronized (Thread1.class) {
                // Thread1.class.wait(); Waits current thread but releases lock hence another thread can also obtain lock.
                // All thread will enter WAITING state.

                Thread.sleep(5000); // Sleeps current thread but locks it hence another thread cannot obtain lock.
                // 1st Thread which obtains lock will enter TIMED_WAITING state. Others will be in BLOCKED state
            }
        } catch (InterruptedException e) {
            System.out.println("Sleep Interrupted. Exiting....");
        }
    }
}
