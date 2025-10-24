package edu.princeton.cs.algs4.BTSort2;

import edu.princeton.cs.algs4.BTSort1.InsertionSort;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

import java.util.Arrays;

public class QuickSort {
    public static void quickSort(int[] a) {
        sort(a, 0, a.length - 1);
    }

    public static void quickSortShuffle(int[] a) {
        StdRandom.shuffle(a);
        sort(a, 0, a.length - 1);
    }

    private static void sort(int[] a, int lo, int hi) {
        if (hi <= lo) return;
        int j = partition(a, lo, hi);
        sort(a, lo, j - 1);
        sort(a, j + 1, hi);
    }

    private static int partition(int[] a, int lo, int hi) {
        int pivot = a[lo];
        int i = lo + 1, j = hi;
        while (true) {
            while (i <= hi && a[i] < pivot) i++;
            while (j >= lo + 1 && a[j] > pivot) j--;
            if (i >= j) break;
            swap(a, i, j);
        }
        swap(a, lo, j);
        return j;
    }

    private static void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    public static int[] readFromFile(String filePath) {
        In in = new In(filePath);
        return in.readAllInts();
    }

    public static double measureSortTime(int[] a) {
        int[] copy = Arrays.copyOf(a, a.length);
        long start = System.nanoTime();
        quickSort(copy);
        long end = System.nanoTime();
        return (end - start) / 1_000_000.0;
    }

    public static double measureShuffleSortTime(int[] a) {
        int[] copy = Arrays.copyOf(a, a.length);
        long start = System.nanoTime();
        quickSortShuffle(copy);
        long end = System.nanoTime();
        return (end - start) / 1_000_000.0;
    }

    public static double averageTime(int[] data, int repeat, boolean shuffle) {
        double total = 0;
        for (int i = 0; i < repeat; i++) {
            total += shuffle ? measureShuffleSortTime(data) : measureSortTime(data);
        }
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

    // =================== MAIN TEST ===================
    public static void main(String[] args) {
        String[] fileNames = {
                "D:\\Project\\Java\\Algorithms\\Test\\algs4-data\\1Kints.txt",
                "D:\\Project\\Java\\Algorithms\\Test\\algs4-data\\4Kints.txt",
                "D:\\Project\\Java\\Algorithms\\Test\\algs4-data\\8Kints.txt"
        };

        int[] sizes = {1000, 4000, 8000, 16000};

        StdOut.printf("%-15s %-10s %-15s %-15s %-15s %-15s\n",
                "Loại dữ liệu", "Kích thước", "Quick(ms)", "Quick+Shuffle(ms)", "Merge(ms)", "Insertion(ms)");

        // =================== DỮ LIỆU TỪ FILE ===================
        for (String file : fileNames) {
            int[] data = readFromFile(file);
            double tQuick = averageTime(data, 3, false);
            double tQuickShuf = averageTime(data, 3, true);
            double tMerge = MergeSort.averageTime(data, 3);
            double tIns = InsertionSort.averageTime(data, 3);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f %-15.3f %-15.3f\n",
                    "Từ file", data.length, tQuick, tQuickShuf, tMerge, tIns);
        }

        // =================== DỮ LIỆU NGẪU NHIÊN ===================
        for (int n : sizes) {
            int[] data = randomData(n);
            double tQuick = averageTime(data, 5, false);
            double tQuickShuf = averageTime(data, 5, true);
            double tMerge = MergeSort.averageTime(data, 5);
            double tIns = InsertionSort.averageTime(data, 5);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f %-15.3f %-15.3f\n",
                    "Ngẫu nhiên", n, tQuick, tQuickShuf, tMerge, tIns);
        }

        // =================== DỮ LIỆU SẮP XẾP XUÔI ===================
        for (int n : sizes) {
            int[] data = sortedData(n);
            double tQuick = averageTime(data, 3, false);
            double tQuickShuf = averageTime(data, 3, true);
            double tMerge = MergeSort.averageTime(data, 3);
            double tIns = InsertionSort.averageTime(data, 3);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f %-15.3f %-15.3f\n",
                    "Sắp xếp xuôi", n, tQuick, tQuickShuf, tMerge, tIns);
        }

        // =================== DỮ LIỆU SẮP XẾP NGƯỢC ===================
        for (int n : sizes) {
            int[] data = reverseData(n);
            double tQuick = averageTime(data, 3, false);
            double tQuickShuf = averageTime(data, 3, true);
            double tMerge = MergeSort.averageTime(data, 3);
            double tIns = InsertionSort.averageTime(data, 3);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f %-15.3f %-15.3f\n",
                    "Sắp xếp ngược", n, tQuick, tQuickShuf, tMerge, tIns);
        }

        // =================== DỮ LIỆU BẰNG NHAU ===================
        for (int n : sizes) {
            int[] data = equalData(n);
            double tQuick = averageTime(data, 3, false);
            double tQuickShuf = averageTime(data, 3, true);
            double tMerge = MergeSort.averageTime(data, 3);
            double tIns = InsertionSort.averageTime(data, 3);
            StdOut.printf("%-15s %-10d %-15.3f %-15.3f %-15.3f %-15.3f\n",
                    "Bằng nhau", n, tQuick, tQuickShuf, tMerge, tIns);
        }
    }
}
