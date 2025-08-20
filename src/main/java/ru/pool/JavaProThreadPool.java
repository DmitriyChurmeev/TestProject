package ru.pool;

import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

public class JavaProThreadPool implements CustomThreadPool {
    private final LinkedList<Runnable> taskQueue;
    private final LinkedList<Worker> workers;

    private final AtomicBoolean isShutdown;
    private final Object monitor = new Object();

    public JavaProThreadPool(int threadPoolSize) {

        this.taskQueue = new LinkedList<>();
        this.workers = new LinkedList<>();
        this.isShutdown = new AtomicBoolean(false);

        for (int i = 0; i < threadPoolSize; i++) {
            Worker worker = new Worker("JavaProThreadPool-" + i, this);
            workers.add(worker);
            worker.start();
        }
    }

    @Override
    public void execute(Runnable runnableTask) {
        if (isShutdown.get()) {
            throw new IllegalStateException("Thread Pool не активен!");
        }

        try {
            taskQueue.add(runnableTask);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void shutdown() {

        synchronized (monitor) {
            if (isShutdown()) {
                return;
            }

            isShutdown.set(true);
        }
    }

    @Override
    public void awaitTermination() {
        synchronized (monitor) {
            isShutdown.set(true);

            for (Worker worker : workers) {
                worker.interrupt();
            }
        }
    }

    @Override
    public boolean isShutdown() {
        return isShutdown.get();
    }

    @Override
    public Runnable getTaskNextQueue() {
        synchronized (monitor) {
            return taskQueue.poll();
        }
    }

}