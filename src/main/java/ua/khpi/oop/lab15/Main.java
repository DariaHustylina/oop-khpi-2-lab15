package ua.khpi.oop.lab15;

import ua.khpi.oop.lab15.model.RequestQueue;
import ua.khpi.oop.lab15.model.SafeRequestQueue;
import ua.khpi.oop.lab15.model.UnsafeRequestQueue;
import ua.khpi.oop.lab15.task.OperatorTask;

public class Main {
    // 4 потоки по 100 000 ітерацій
    private static final int THREADS = 4;
    private static final int ITERATIONS = 100_000;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Черга звернень ===");
        System.out.printf("Потоків: %d, Ітерацій на потік: %d%n", THREADS, ITERATIONS);
        int expectedTotal = THREADS * ITERATIONS;

        // Несинхронізований (небезпечний) сценарій
        System.out.println("\n--- Сценарій 1: Небезпечний доступ (Unsafe) ---");
        RequestQueue unsafeQueue = new UnsafeRequestQueue();
        long unsafeTime = runScenario(unsafeQueue);
        System.out.println("Очікувано оброблено: " + expectedTotal);
        System.out.println("Фактично оброблено:  " + unsafeQueue.getTotalProcessed());
        System.out.println("Активних запитів (очікується 0): " + unsafeQueue.getActiveCount());
        System.out.println("Час виконання: " + unsafeTime + " мс");

        // Синхронізований сценарій
        System.out.println("\n--- Сценарій 2: Синхронізований доступ (Safe) ---");
        RequestQueue safeQueue = new SafeRequestQueue();
        long safeTime = runScenario(safeQueue);
        System.out.println("Очікувано оброблено: " + expectedTotal);
        System.out.println("Фактично оброблено:  " + safeQueue.getTotalProcessed());
        System.out.println("Активних запитів (очікується 0): " + safeQueue.getActiveCount());
        System.out.println("Час виконання: " + safeTime + " мс");

        // Послідовне виконання для порівняння часу
        System.out.println("\n--- Сценарій 3: Послідовне виконання (1 потік) ---");
        RequestQueue seqQueue = new SafeRequestQueue();
        long startSeq = System.nanoTime();
        new OperatorTask(seqQueue, expectedTotal).run();
        long seqTime = (System.nanoTime() - startSeq) / 1_000_000;
        System.out.println("Час виконання: " + seqTime + " мс");

        System.out.printf("\nАналіз продуктивності: Паралельно %d мс vs Послідовно %d мс%n", safeTime, seqTime);
    }

    private static long runScenario(RequestQueue queue) throws InterruptedException {
        Thread[] threads = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) {
            threads[i] = new Thread(new OperatorTask(queue, ITERATIONS), "Op-" + i);
        }

        long start = System.nanoTime();
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join(); // Очікування завершення
        long duration = (System.nanoTime() - start) / 1_000_000;

        return duration;
    }
}