package TP2;

public class SingletonNaif {
    private static SingletonNaif instance;

    private SingletonNaif() {
        System.out.println("SingletonNaif :");
    }

    public static SingletonNaif getInstance() {
        if (instance == null) {            // ← fenêtre de race condition
            instance = new SingletonNaif();
        }
        return instance;
    }


}
