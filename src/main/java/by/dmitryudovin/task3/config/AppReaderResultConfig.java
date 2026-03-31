package by.dmitryudovin.task3.config;

import by.dmitryudovin.task3.entity.Server;
import by.dmitryudovin.task3.entity.TaskSpec;

import java.util.List;

public class AppReaderResultConfig {
    private final int storageCapacity;
    private final int initialOccupied;
    private final List<Server> servers;
    private final List<TaskSpec> tasks;

    public AppReaderResultConfig(int storageCapacity, int initialOccupied, List<Server> servers,
                                 List<TaskSpec> tasks) {
        this.storageCapacity = storageCapacity;
        this.initialOccupied = initialOccupied;
        this.servers = servers;
        this.tasks = tasks;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    public int getInitialOccupied() {
        return initialOccupied;
    }

    public List<Server> getServers() {
        return servers;
    }

    public List<TaskSpec> getTasks() {
        return tasks;
    }

}
