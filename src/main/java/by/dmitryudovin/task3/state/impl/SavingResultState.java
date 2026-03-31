package by.dmitryudovin.task3.state.impl;

import by.dmitryudovin.task3.state.TaskState;

public class SavingResultState implements TaskState {

    @Override
    public String name() {
        return "SAVE";
    }
}
