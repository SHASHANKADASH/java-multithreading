package org.shashanka.basic;

public class RunnableTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread using runnable");
    }
}
