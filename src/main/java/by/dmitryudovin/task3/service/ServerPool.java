package by.dmitryudovin.task3.service;

import by.dmitryudovin.task3.entity.Server;

import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ServerPool {
    private final List<Server> servers;
    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition serverAvailable = lock.newCondition();

    public ServerPool(List<Server> servers) {
        this.servers = servers;
    }

    public Server takeServer(int requiredCapacity) throws InterruptedException {
        lock.lock();
        try {
            while (true) {
                for (Server server : servers) {
                    if (!server.isBusy() && server.getCapacity() >= requiredCapacity) {
                        server.setBusy(true);
                        return server;
                    }
                }
                serverAvailable.await();
            }
        } finally {
            lock.unlock();
        }
    }

    public void releaseServer(Server server) {
        lock.lock();
        try {
            server.setBusy(false);
            serverAvailable.signalAll();
        } finally {
            lock.unlock();
        }
    }

}
