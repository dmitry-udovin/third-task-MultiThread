package by.dmitryudovin.task3.app;

import by.dmitryudovin.task3.config.AppReaderResultConfig;
import by.dmitryudovin.task3.config.ConfigReader;
import by.dmitryudovin.task3.entity.Storage;
import by.dmitryudovin.task3.service.DataCenterTask;
import by.dmitryudovin.task3.service.ServerPool;
import by.dmitryudovin.task3.service.TaskReport;
import by.dmitryudovin.task3.singleton.DataCenterContext;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        try {
            ConfigReader configReader = new ConfigReader();
            AppReaderResultConfig config = configReader.read("app.properties");

            Storage storage = new Storage(config.getStorageCapacity(), config.getInitialOccupied());

            ServerPool serverPool = new ServerPool(config.getServers());

            DataCenterContext.getInstance().setStorage(storage);
            DataCenterContext.getInstance().setServerPool(serverPool);

            ExecutorService executorService = Executors.newFixedThreadPool(config.getTasks().size());

            List<Future<TaskReport>> futures = new ArrayList<>();

            for (var taskSpec : config.getTasks()) {
                futures.add(executorService.submit(new DataCenterTask(taskSpec)));
            }

            for (Future<TaskReport> future : futures) {
                TaskReport report = future.get();
                System.out.println(report);
            }

            executorService.shutdown();
            executorService.awaitTermination(1, TimeUnit.MINUTES);

            System.out.println("All tasks completed");
            System.out.println("Final storage occupied: " + storage.getOccupied());

        } catch (Exception exp) {
            exp.printStackTrace();
        }
    }
}
