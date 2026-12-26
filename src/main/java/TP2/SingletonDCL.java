package TP2;

public class SingletonDCL {
    private static volatile SingletonDCL instance;   // volatile est OBLIGATOIRE

    private SingletonDCL() {}

    public static SingletonDCL getInstance() {
        if (instance == null) {                      // 1er test, sans verrou (rapide)
            synchronized (SingletonDCL.class) {
                if (instance == null) {              // 2e test, sous verrou
                    instance = new SingletonDCL();
                }
            }
        }
        return instance;
    }

    static void reset() { instance = null; }
}
