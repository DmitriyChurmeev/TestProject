package ru.pool;

public interface CustomThreadPool {

    void execute(Runnable runnableTask);

    void shutdown();

    void awaitTermination();

    boolean isShutdown();

    Runnable getTaskNextQueue();
}
