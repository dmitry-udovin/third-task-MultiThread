package by.dmitryudovin.task3.entity;

public class Server {
    private final String id;
    private final int capacity;
    private boolean busy;

    public Server(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        busy = false;
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isBusy() {
        return busy;
    }

    public void setBusy(boolean busy) {
        this.busy = busy;
    }

}
