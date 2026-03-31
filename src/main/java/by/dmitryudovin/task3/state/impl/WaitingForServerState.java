package by.dmitryudovin.task3.state.impl;

import by.dmitryudovin.task3.state.TaskState;

public class WaitingForServerState implements TaskState {

    @Override
    public String name() {
        return "WAITING";
    }
}
