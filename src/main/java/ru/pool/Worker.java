package ru.pool;

class Worker extends Thread {
    private final CustomThreadPool threadPool;

    public Worker(String name, JavaProThreadPool threadPool) {
        super(name);
        this.threadPool = threadPool;
        setDaemon(false);
    }

    @Override
    public void run() {

        while (!threadPool.isShutdown()) {
            try {
                Runnable task = threadPool.getTaskNextQueue();
                if (task != null) {
                    task.run();
                } else if (threadPool.isShutdown()) {
                    System.out.println("Поток " + getName() + " завершил работу");
                    break;
                }
            } catch (Exception e) {
                System.out.println("Поток " + getName() + " завершил работу c ошибкой" + e.getMessage());
                if (threadPool.isShutdown()) {
                    break;
                }
                Thread.currentThread().interrupt();
            }
        }
    }
}
