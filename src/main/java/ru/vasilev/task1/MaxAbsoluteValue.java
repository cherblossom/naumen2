package ru.vasilev.task1;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class MaxAbsoluteValue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;

        try {
            System.out.println("Введите размер массива:");
            n = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Введите целое число больше 0");
            return;
        }

        if (n < 0) {
            System.out.println("Размер массива не может быть отрицательным!");
            return;
        } else if (n == 0) {
            System.out.println("Пустой массив без элементов, невозможно найти максимальный элемент");
            return;
        }

        int[] arr = generateRandomArray(n);

        System.out.println(Arrays.toString(arr));

        System.out.println(maxAbsoluteValue(arr));
    }

    private static int[] generateRandomArray(int n) {
        Random rand = new Random();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(1001) - 500; // генерация чисел от -500 до 500
        }

        return arr;
    }

    private static int maxAbsoluteValue(int[] arr) {
        int result = 0;
        for (int num : arr) {
            result = Math.max(result, Math.abs(num));
        }
        return result;
    }
}
