package org.shashanka.synchronization;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ProducerConsumerExample {
    public static void main(String[] args) throws InterruptedException {
        Buffer buffer = new Buffer();
        Thread producerThread = new Thread(() -> {
            try {
                buffer.produce(5);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread consumerThread = new Thread(() -> {
            try {
                buffer.consume();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        producerThread.start();
        consumerThread.start();
        producerThread.join();
        consumerThread.join();
    }
}

class Buffer {

    private int data;
    private boolean available = false;

    private final ReentrantLock lock =
            new ReentrantLock();

    private final Condition notEmpty =
            lock.newCondition();

    private final Condition notFull =
            lock.newCondition();

    public void produce(int value)
            throws InterruptedException {

        lock.lock();

        try {

            while (available) {
                notFull.await();
            }

            data = value;
            available = true;

            System.out.println(
                    "Produced: " + value
            );
            notEmpty.signal();

        } finally {
            lock.unlock();
        }
    }

    public void consume()
            throws InterruptedException {

        lock.lock();

        try {

            while (!available) {
                notEmpty.await();
            }

            System.out.println(
                    "Consumed: " + data
            );

            available = false;

            notFull.signal();

        } finally {
            lock.unlock();
        }
    }
}