package org.shashanka.threadstates;

public class ThreadRunner {
    /**
     * States in thread:
     * {@code NEW} : Thread is created but not started
     * {@code RUNNABLE} : Thread is ready for running
     * {@code BLOCKED} : Waiting to acquire a monitor lock held by another thread. Happens with {@code synchronized}
     * {@code WAITING} : Waiting indefinitely for another thread. Happens with join(), wait(), LockSupport.park()
     * {@code TIMED_WAITING}: Waiting for a specific amount of time. Methods sleep(ms), wait(timeout), join(timeout)
     */
    public static void main(String[] args) throws InterruptedException {
        // Thread created
        final Thread1 thread1 = new Thread1();
        final Thread1 thread2 = new Thread1();
        System.out.println(thread1.getState()); // Prints NEW
        // Enters runnable state
        thread1.start();
        System.out.println(thread1.getState()); // Prints RUNNABLE
        Thread.sleep(1000);
        System.out.println(thread1.getState()); // Prints TIMED WAITING
        thread2.start();
        Thread.sleep(1000);
        System.out.println(thread2.getState()); // PRINTS BLOCKED
        thread1.interrupt(); // Interrupts thread1 which has entered sleep state. Check Thread1 impl.
        thread1.join(); // Pauses the current thread (main in this case) till thread 1 has finished execution
        thread2.interrupt(); // Interrupts thread2 which has entered sleep state. Check Thread1 impl.
        thread2.join(); // Pauses the current thread (main in this case) till thread 2 has finished execution
        System.out.println(thread1.getState()); // Prints TERMINATED
    }
}
