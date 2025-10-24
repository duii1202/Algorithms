package edu.princeton.cs.algs4.HangDoiUuTien;

import edu.princeton.cs.algs4.Heap;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;

public class TestHeapSort {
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
        for(String fileName : fileNames) {
            int[] a = readFromFile(fileName);
            Integer[] b = new Integer[a.length];
            for (int i = 0; i < a.length; i++) {
                b[i] = a[i];
            }
            Heap.sort(b);

            // In ra kết quả sau khi sắp xếp
            for (int i = 0; i < a.length; i++) {
                StdOut.println(b[i]);
            }

            StdOut.println("\n\n");
            StdOut.println("****************");
            StdOut.println("\n\n");

        }
    }
}
