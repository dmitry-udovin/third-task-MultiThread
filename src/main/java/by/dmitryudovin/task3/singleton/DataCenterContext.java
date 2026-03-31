package by.dmitryudovin.task3.singleton;

import by.dmitryudovin.task3.entity.Storage;
import by.dmitryudovin.task3.service.ServerPool;

public class DataCenterContext {
    private Storage storage;
    private ServerPool serverPool;

    private DataCenterContext() {
    }

    private static class Holder {
        private static final DataCenterContext INSTANCE = new DataCenterContext();
    }

    public static DataCenterContext getInstance() {
        return Holder.INSTANCE;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    public ServerPool getServerPool() {
        return serverPool;
    }

    public void setServerPool(ServerPool serverPool) {
        this.serverPool = serverPool;
    }

}