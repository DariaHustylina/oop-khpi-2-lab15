package ua.khpi.oop.lab15.model;

import java.util.LinkedList;
import java.util.Queue;

public class SafeRequestQueue implements RequestQueue {
    private final Queue<Request> queue = new LinkedList<>();
    private int activeCount = 0;
    private int totalProcessed = 0;

    @Override
    public synchronized void enqueue(Request req) {
        queue.add(req);
        activeCount++;
        totalProcessed++;
    }

    @Override
    public synchronized Request dequeue() {
        if (activeCount > 0) {
            activeCount--;
            return queue.poll();
        }
        return null;
    }

    @Override
    public synchronized int getActiveCount() { return activeCount; }

    @Override
    public synchronized int getTotalProcessed() { return totalProcessed; }
}