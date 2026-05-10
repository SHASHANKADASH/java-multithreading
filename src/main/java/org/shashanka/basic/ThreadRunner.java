package org.shashanka.basic;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadRunner {
    public static void main(String[] args) {
        // Using thread class
        final Thread1 thread1 = new Thread1();
        thread1.start();

        // Using runnable interface - wrong way.
        // This doesn't create a new thread and executes it the caller's thread.
        // It will block the caller, in this case the main thread till task1 is completed. Hence, it is synchronous.
        // Can be called many times like a regular method.
        final RunnableTask task1 = new RunnableTask();
        task1.run();

        // Using runnable interface.
        // This created a new Thread as we are passing the task2 to the Thread constructor.
        // This is async, i.e. doesn't wait for task2 to complete.
        // Triggers a native call (start0()) to setup the thread before calling run().
        final RunnableTask task2 = new RunnableTask();
        final Thread thread2 = new Thread(task2);
        thread2.start();
        // thread.start(); throws IllegalThreadStateException

        // Using lambda expressions
        final Thread thread3 = new Thread(() -> {
            System.out.println("Using lambda expressions.");
        });
        thread3.start();

        // Using anonymous class
        // This class is without a name and is extending Thread1.
        // It provides its own implementation for run()
        final Thread thread4 = new Thread(
                new Thread1() {
                    @Override
                    public void run() {
                        System.out.println("Running using anonymous class");
                    }
                }
        );
        thread4.start();

        // Using Executor Service
        // This gives us two threads.
        final ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.submit(() -> {
            System.out.println("Using Executor service 1 " + Thread.currentThread().getName());
        });
        executorService.submit(() -> {
            System.out.println("Using Executor service 2" + Thread.currentThread().getName());
        });
        // This one will be added to queue and waits for either of the above to finish.
        executorService.submit(() -> {
            System.out.println("Using Executor service 3 " + Thread.currentThread().getName());
        });
        executorService.shutdown();
    }
}
