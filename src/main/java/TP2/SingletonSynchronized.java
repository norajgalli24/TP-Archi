package TP2;

public class SingletonSynchronized {
    private static SingletonSynchronized instance;

    private SingletonSynchronized() {
        System.out.println("SingletonSynchronized :");
    }

    public static synchronized SingletonSynchronized getInstance() {
        if (instance == null) {
            instance = new SingletonSynchronized();
        }
        return instance;
    }

    static void reset() { instance = null; }
}
