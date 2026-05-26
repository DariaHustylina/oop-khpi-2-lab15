package ua.khpi.oop.lab15;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.khpi.oop.lab15.model.Request;
import ua.khpi.oop.lab15.model.SafeRequestQueue;
import ua.khpi.oop.lab15.task.OperatorTask;

import static org.junit.jupiter.api.Assertions.*;

class SafeRequestQueueTest {
    private SafeRequestQueue queue;

    @BeforeEach
    void setUp() {
        queue = new SafeRequestQueue();
    }

    @Test
    void testBasicEnqueueDequeue() {
        queue.enqueue(new Request(1, "Test"));
        assertEquals(1, queue.getActiveCount());
        assertEquals(1, queue.getTotalProcessed());

        Request req = queue.dequeue();
        assertNotNull(req);
        assertEquals(1, req.id());
        assertEquals(0, queue.getActiveCount());
        assertEquals(1, queue.getTotalProcessed());
    }

    @Test
    void testDequeueEmptyQueue() {
        assertNull(queue.dequeue());
        assertEquals(0, queue.getActiveCount());
    }

    @Test
    void testConcurrentIntegrity() throws InterruptedException {
        int threads = 4;
        int iterations = 10_000;
        Thread[] workers = new Thread[threads];

        for (int i = 0; i < threads; i++) {
            workers[i] = new Thread(new OperatorTask(queue, iterations));
            workers[i].start();
        }

        for (Thread t : workers) {
            t.join(); // Очікування завершення
        }

        // Оскільки кожен потік робить enqueue і dequeue, черга має бути порожньою
        assertEquals(0, queue.getActiveCount());
        // Загальна кількість оброблених має точно збігатися
        assertEquals(threads * iterations, queue.getTotalProcessed());
    }
}