package ua.khpi.oop.lab15.model;

public interface RequestQueue {
    void enqueue(Request req);
    Request dequeue();
    int getActiveCount();
    int getTotalProcessed();
}