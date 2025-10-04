package ru.vasilev.task5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        int n;

        try {
            System.out.println("Введите количество секунд");
            n = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Введите число");
            return;
        }

        CountdownTimer timer = new CountdownTimer(n);
        timer.start();


        Thread.sleep(4000);
        timer.stop();
    }
}
