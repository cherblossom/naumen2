package ru.vasilev.task5;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CountdownTimer implements Task{
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean running;
    private final int startSeconds;

    public CountdownTimer(int seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException("Введите положительное число");
        }
        this.startSeconds = seconds;
    }

    @Override
    public void start() {
        if (running) {
            System.out.println("Таймер уже запущен!");
            return;
        }

        running = true;

        executor.submit(() -> {
            int seconds = startSeconds;
            try {
                while (running && seconds >= 0) {
                    System.out.println("Осталось: " + seconds + " сек.");
                    Thread.sleep(1000);
                    seconds--;
                }
                if (seconds < 0) {
                    System.out.println("Время вышло!");
                }
            } catch (InterruptedException e) {
                System.out.println("Таймер был прерван.");
                Thread.currentThread().interrupt();
            }
        });
    }

    @Override
    public void stop() {
        if (!running) {
            System.out.println("Таймер не запущен.");
            return;
        }

        running = false;
        System.out.println("Таймер остановлен.");
        executor.shutdown();
    }
}
