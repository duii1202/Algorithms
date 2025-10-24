package edu.princeton.cs.algs4.BTSort1;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

import java.util.Arrays;

public class SelectionSort {

    public static void selectionSort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[min]) min = j;
            }
            int temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }
    }

    public static double measureSortTime(int[] a) {
        int[] copy = Arrays.copyOf(a, a.length);
        long start = System.nanoTime();
        selectionSort(copy);
        long end = System.nanoTime();
        return (end - start) / 1_000_000.0;
    }

    public static double averageTime(int[] data, int repeat) {
        double total = 0;
        for (int i = 0; i < repeat; i++) total += measureSortTime(data);
        return total / repeat;
    }

    public static int[] randomData(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = StdRandom.uniformInt(1_000_000);
        return a;
    }

    public static int[] sortedData(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        return a;
    }

    public static int[] reverseData(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = n - i;
        return a;
    }

    public static int[] equalData(int n) {
        int[] a = new int[n];
        Arrays.fill(a, 7);
        return a;
    }

    public static int[] readFromFile(String filePath) {
        In in = new In(filePath);
        return in.readAllInts();
    }

    public static void main(String[] args) {
        String[] fileNames = {
                "D:\\Project\\Java\\Algorithms\\Test\\algs4-data\\1Kints.txt",
                "D:\\Project\\Java\\Algorithms\\Test\\algs4-data\\4Kints.txt",
                "D:\\Project\\Java\\Algorithms\\Test\\algs4-data\\8Kints.txt"
        };

        int[] sizes = {1000, 4000, 8000, 16000};

        StdOut.printf("%-15s %-10s %-15s %-15s\n", "Loại dữ liệu", "Kích thước", "Selection(ms)", "Insertion(ms)");

        for (String file : fileNames) {
            int[] data = readFromFile(file);
            double tSel = averageTime(data, 3);
            double tIns = InsertionSort.averageTime(data, 3);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f\n", "Từ file", data.length, tSel, tIns);
        }

        for (int n : sizes) {
            int[] data = randomData(n);
            double tSel = averageTime(data, 5);
            double tIns = InsertionSort.averageTime(data, 5);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f\n", "Ngẫu nhiên", n, tSel, tIns);
        }

        for (int n : sizes) {
            int[] data = sortedData(n);
            double tSel = averageTime(data, 3);
            double tIns = InsertionSort.averageTime(data, 3);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f\n", "Sắp xếp xuôi", n, tSel, tIns);
        }

        for (int n : sizes) {
            int[] data = reverseData(n);
            double tSel = averageTime(data, 3);
            double tIns = InsertionSort.averageTime(data, 3);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f\n", "Sắp xếp ngược", n, tSel, tIns);
        }

        for (int n : sizes) {
            int[] data = equalData(n);
            double tSel = averageTime(data, 3);
            double tIns = InsertionSort.averageTime(data, 3);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f\n", "Bằng nhau", n, tSel, tIns);
        }
    }
}
