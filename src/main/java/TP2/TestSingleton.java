package TP2;

import java.util.Set;
import java.util.concurrent.*;
import java.util.function.Supplier;

public class TestSingleton {

    static final int NB_THREADS = 1000;
    static final int NB_REPETITIONS = 5;

    // Methode pour tester un Singleton
    public static void tester(String nom, Supplier<Object> fournisseur)
            throws InterruptedException {

        System.out.println("\n===== " + nom + " =====");

        // Repeter le test 5 fois
        for (int r = 1; r <= NB_REPETITIONS; r++) {

            // Stocker les objets differents
            Set<Object> instances = ConcurrentHashMap.newKeySet();

            // Attendre le signal de depart
            CountDownLatch depart = new CountDownLatch(1);

            // Attendre la fin des 1000 threads
            CountDownLatch fin = new CountDownLatch(NB_THREADS);

            long debut = System.nanoTime();

            try (ExecutorService executor =
                         Executors.newVirtualThreadPerTaskExecutor()) {

                // Creer 1000 Virtual Threads
                for (int i = 0; i < NB_THREADS; i++) {

                    executor.submit(() -> {

                        try {
                            depart.await();

                            Object objet = fournisseur.get();

                            instances.add(objet);

                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();

                        } finally {
                            fin.countDown();
                        }
                    });
                }

                // Lancer les threads
                depart.countDown();

                // Attendre leur fin
                fin.await();
            }

            long temps = System.nanoTime() - debut;

            System.out.println(
                    "Repetition " + r
                            + " : " + instances.size()
                            + " instance(s)"
                            + " | Temps : " + temps / 1_000_000.0 + " ms"
            );
        }
    }

    public static void main(String[] args) throws InterruptedException {

        tester("Singleton Naif",
                () -> SingletonNaif.getInstance());

        tester("Singleton Eager",
                () -> SingletonEager.getInstance());

        tester("Singleton Synchronized",
                () -> SingletonSynchronized.getInstance());

        tester("Singleton DCL",
                () -> SingletonDCL.getInstance());

        tester("Singleton Bill Pugh",
                () -> SingletonBillPugh.getInstance());
    }
}