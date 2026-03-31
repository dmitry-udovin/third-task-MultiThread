package by.dmitryudovin.task3.state.impl;

import by.dmitryudovin.task3.state.TaskState;

public class CompletedState implements TaskState {

    @Override
    public String name() {
        return "COMPLETED";
    }
}
