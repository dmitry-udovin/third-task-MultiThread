package by.dmitryudovin.task3.service;

import by.dmitryudovin.task3.entity.Server;
import by.dmitryudovin.task3.entity.TaskSpec;
import by.dmitryudovin.task3.singleton.DataCenterContext;
import by.dmitryudovin.task3.state.TaskState;
import by.dmitryudovin.task3.state.impl.CompletedState;
import by.dmitryudovin.task3.state.impl.CreatedState;
import by.dmitryudovin.task3.state.impl.LoadingDataState;
import by.dmitryudovin.task3.state.impl.ProcessingState;
import by.dmitryudovin.task3.state.impl.SavingResultState;
import by.dmitryudovin.task3.state.impl.WaitingForServerState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class DataCenterTask implements Callable<TaskReport> {
    private static final Logger logger = LogManager.getLogger(DataCenterTask.class);
    private final TaskSpec taskSpec;

    private final ReentrantLock stateLock = new ReentrantLock();
    private TaskState state = new CreatedState();

    public DataCenterTask(TaskSpec taskSpec) {
        this.taskSpec = taskSpec;
    }

    @Override
    public TaskReport call() throws Exception {
        Server server = null;

        try {
            logger.info("Task {} started", taskSpec.getId());

            setState(new WaitingForServerState());

            server = DataCenterContext.getInstance()
                    .getServerPool()
                    .takeServer(taskSpec.getRequiredServerCapacity());

            setState(new LoadingDataState());

            DataCenterContext.getInstance()
                    .getStorage()
                    .takeInputData(taskSpec.getInputDataSize());

            setState(new ProcessingState());
            TimeUnit.MILLISECONDS.sleep(taskSpec.getProcessingTimeMs());

            setState(new SavingResultState());
            DataCenterContext.getInstance()
                    .getStorage()
                    .saveResultData(taskSpec.getResultDataSize());

            setState(new CompletedState());
            return new TaskReport(taskSpec.getId(), server.getId(), getStateName());
        } finally {
            if (server != null) {
                DataCenterContext.getInstance().
                        getServerPool().
                        releaseServer(server);
            }
        }

    }

    private void setState(TaskState newState) {
        stateLock.lock();
        try {
            state = newState;
            logger.info("Task {} -> state {}", taskSpec.getId(), state.name());
        } finally {
            stateLock.unlock();
        }
    }

    private String getStateName() {
        stateLock.lock();
        try {
            return state.name();
        } finally {
            stateLock.unlock();
        }
    }

}
