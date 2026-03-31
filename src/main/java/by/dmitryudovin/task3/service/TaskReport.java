package by.dmitryudovin.task3.service;

public class TaskReport {
    private final String taskId;
    private final String serverId;
    private final String finalState;

    public TaskReport(String taskId, String serverId, String finalState) {
        this.taskId = taskId;
        this.serverId = serverId;
        this.finalState = finalState;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getServerId() {
        return serverId;
    }

    public String getFinalState() {
        return finalState;
    }

    @Override
    public String toString() {
        return "TaskReport{" +
                "taskId='" + taskId + '\'' +
                ", serverId='" + serverId + '\'' +
                ", finalState='" + finalState + '\'' +
                '}';
    }

}
