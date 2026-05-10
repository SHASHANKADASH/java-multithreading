package org.shashanka.synchronization;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {

    public static void main(String[] args) throws InterruptedException {
        BankAccount bankAccount1 = new BankAccount(10000000);
        BankAccount bankAccount2 = new BankAccount(10000000);
        System.out.println("start");

        // To demonstrate result when not using locking. Run multiple times to get mismatch
        //BankAccountNoLock bankAccount1 = new BankAccountNoLock(10000000);
        //BankAccountNoLock bankAccount2 = new BankAccountNoLock(10000000);
        int initBalance = bankAccount1.getBalance() + bankAccount2.getBalance();

        Thread thread1 = new Thread(
                () -> {
                    for (int i = 0; i < 1000; i++) {
                        bankAccount1.transfer(bankAccount2, 50);
                    }
                }
        );
        Thread thread2 = new Thread(
                () -> {
                    for (int i = 0; i < 1000; i++) {
                        bankAccount2.transfer(bankAccount1, 50);
                    }
                }
        );
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        System.out.println("Final Balance Account1 " + bankAccount1.getBalance());
        System.out.println("Final Balance Account2 " + bankAccount2.getBalance());
        System.out.println("Thread calculation success: " + (initBalance==(bankAccount1.getBalance()+bankAccount2.getBalance())));
    }
}

class BankAccount {
    private int balance;
    private final ReentrantLock lock = new ReentrantLock(true);

    public BankAccount(int balance) {
        this.balance = balance;
    }

    public void transfer(BankAccount target, int amount) {
        if (lock.tryLock()) {
            try {
                if (target.lock.tryLock()) {
                    try {
                        if (balance >= amount) {
                            int temp = balance;
                            try {
                                Thread.sleep(1);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            balance = temp - amount;
                            target.balance += amount;
                            System.out.println(Thread.currentThread().getName() + " transferred: " + amount);
                        }
                    } finally {
                        target.lock.unlock();
                    }
                }
            } finally {
                lock.unlock();
            }
        }
    }

    public int getBalance() {
        return balance;
    }
}

class BankAccountNoLock {
    private int balance;

    public BankAccountNoLock(int balance) {
        this.balance = balance;
    }

    public void transfer(BankAccountNoLock target, int amount) {
        if (balance >= amount) {
            int temp = balance;
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            balance = temp - amount;
            target.balance += amount;
            System.out.println(Thread.currentThread().getName() + " transferred: " + amount);
        }
    }

    public int getBalance() {
        return balance;
    }
}
