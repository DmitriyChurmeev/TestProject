package ru.pro;


import ru.pool.JavaProThreadPool;

public class App {

    public static void main(String[] args) throws InterruptedException {
        JavaProThreadPool threadPool = new JavaProThreadPool(10);
        for (int i = 0; i < 100; i++) {
            int finalI = i;
            threadPool.execute(() -> {
                try {
                    Thread.sleep(1000);
                    System.out.println("Hello World! " + finalI);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        Thread.sleep(1000);
        threadPool.shutdown();

        //threadPool.awaitTermination();
    }
}