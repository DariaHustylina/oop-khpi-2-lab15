package ua.khpi.oop.lab15.model;

import java.util.LinkedList;
import java.util.Queue;

public class UnsafeRequestQueue implements RequestQueue {
    private final Queue<Request> queue = new LinkedList<>();
    private int activeCount = 0;
    private int totalProcessed = 0;

    @Override
    public void enqueue(Request req) {
        queue.add(req);

        // Штучне розділення операцій для гарантованого відтворення стану перегонів
        int currentActive = activeCount;
        activeCount = currentActive + 1;

        int currentTotal = totalProcessed;
        totalProcessed = currentTotal + 1;
    }

    @Override
    public Request dequeue() {
        if (activeCount > 0) {
            int currentActive = activeCount;
            activeCount = currentActive - 1;
            return queue.poll();
        }
        return null;
    }

    @Override
    public int getActiveCount() { return activeCount; }

    @Override
    public int getTotalProcessed() { return totalProcessed; }
}