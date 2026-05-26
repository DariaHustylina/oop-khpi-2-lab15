package ua.khpi.oop.lab15.task;

import ua.khpi.oop.lab15.model.Request;
import ua.khpi.oop.lab15.model.RequestQueue;

public class OperatorTask implements Runnable {
    private final RequestQueue queue;
    private final int iterations;

    public OperatorTask(RequestQueue queue, int iterations) {
        this.queue = queue;
        this.iterations = iterations;
    }

    @Override
    public void run() {
        for (int i = 0; i < iterations; i++) {
            // Оператор додає запит
            queue.enqueue(new Request(i, "Data-" + Thread.currentThread().getName()));
            // Оператор одразу обробляє/вилучає запит
            queue.dequeue();
        }
    }
}