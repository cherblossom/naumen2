package ru.vasilev.task2;

import java.util.*;

public class MergeSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;

        try {
            System.out.println("Введите размер списка");
            n = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Введите целое число больше 0");
            return;
        }


        if (n < 0) {
            System.out.println("Размер не может быть отрицательным!");
            return;
        } else if (n == 0) {
            System.out.println("Пустой список без элементов, нечего сортировать");
            return;
        }

        List<Double> list = generateRandomList(n);

        System.out.println("До сортировки:");
        System.out.println(list + "\n");

        List<Double> result = mergeSort(list);
        System.out.println("После сортировки:");
        System.out.println(result);


    }

    private static List<Double> generateRandomList(int n) {
        Random rand = new Random();

        List<Double> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(rand.nextDouble(50) - 25);
        }

        return list;
    }

    private static List<Double> mergeSort(List<Double> list) {
        int size = list.size();

        if (size < 2) {
            return list;
        }

        int mid = size / 2;

        List<Double> left = new ArrayList<>(list.subList(0, mid));
        List<Double> right = new ArrayList<>(list.subList(mid, size));

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    private static List<Double> merge(List<Double> left, List<Double> right) {
        List<Double> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i) <= right.get(j)) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }

        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        return result;
    }
}
