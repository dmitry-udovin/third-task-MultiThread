package by.dmitryudovin.task3.config;

import by.dmitryudovin.task3.entity.Server;
import by.dmitryudovin.task3.entity.TaskSpec;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ConfigReader {

    public AppReaderResultConfig read(String fileName) throws IOException {
        Properties properties = new Properties();

        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                throw new IOException("Файл конфигурации не найден в resources: " + fileName);
            }
            properties.load(inputStream);
        }

        int storageCapacity = Integer.parseInt(properties.getProperty("storage.capacity"));
        int initialOccupied = Integer.parseInt(properties.getProperty("storage.initialOccupied"));

        int serverCount = Integer.parseInt(properties.getProperty("server.count"));
        List<Server> servers = new ArrayList<>();
        for (int i = 1; i <= serverCount; i++) {
            String id = properties.getProperty("server." + i + ".id");
            int capacity = Integer.parseInt(properties.getProperty("server." + i + ".capacity"));

            servers.add(new Server(id, capacity));
        }

        int taskCount = Integer.parseInt(properties.getProperty("task.count"));
        List<TaskSpec> tasks = new ArrayList<>();
        for (int i = 1; i <= taskCount; i++) {
            String id = properties.getProperty("task." + i + ".id");
            int input = Integer.parseInt(properties.getProperty("task." + i + ".input"));
            int result = Integer.parseInt(properties.getProperty("task." + i + ".result"));
            int requiredCapacity = Integer.parseInt(properties.getProperty("task." + i + ".requiredCapacity"));
            long processingMs = Long.parseLong(properties.getProperty("task." + i + ".processingMs"));

            tasks.add(new TaskSpec(id, input, result, requiredCapacity, processingMs));
        }

        return new AppReaderResultConfig(storageCapacity, initialOccupied, servers, tasks);
    }

}