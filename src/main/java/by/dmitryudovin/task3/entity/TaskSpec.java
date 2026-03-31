package by.dmitryudovin.task3.entity;

public class TaskSpec {
    private final String id;
    private final int inputDataSize;
    private final int resultDataSize;
    private final int requiredServerCapacity;
    private final long processingTimeMs;

    public TaskSpec(String id, int inputDataSize, int resultDataSize,
                    int requiredServerCapacity, long processingTimeMs) {
        this.id = id;
        this.inputDataSize = inputDataSize;
        this.resultDataSize = resultDataSize;
        this.requiredServerCapacity = requiredServerCapacity;
        this.processingTimeMs = processingTimeMs;
    }

    public String getId() {
        return id;
    }

    public int getInputDataSize() {
        return inputDataSize;
    }

    public int getResultDataSize() {
        return resultDataSize;
    }

    public int getRequiredServerCapacity() {
        return requiredServerCapacity;
    }

    public long getProcessingTimeMs() {
        return processingTimeMs;
    }

}
