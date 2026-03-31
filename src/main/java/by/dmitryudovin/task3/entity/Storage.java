package by.dmitryudovin.task3.entity;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Storage {
    private final int capacity;
    private int occupied;

    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition enoughData = lock.newCondition();
    private final Condition enoughSpace = lock.newCondition();


    public Storage(int capacity, int occupied) {
        this.capacity = capacity;
        this.occupied = occupied;
    }

    public void takeInputData(int size) throws InterruptedException {
        lock.lock();
        try {
            while (occupied < size) {
                // не хватает данных из хранилища
                enoughData.await();
            }
            occupied -= size;
            enoughSpace.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void saveResultData(int size) throws InterruptedException {
        lock.lock();
        try {
            while (occupied + size > capacity) {
                enoughSpace.await();
            }
            occupied += size;
            enoughData.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupied() {
        lock.lock();
        try {
            return occupied;
        } finally {
            lock.unlock();
        }
    }

}
