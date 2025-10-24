package edu.princeton.cs.algs4.HangDoiUuTien;

import edu.princeton.cs.algs4.MaxPQ;
import edu.princeton.cs.algs4.StdOut;

public class TestMaxPQ {
    public static void main(String[] args) {
        MaxPQ<Integer> pq = new MaxPQ<>();

        pq.insert(10);
        pq.insert(4);
        pq.insert(7);
        pq.insert(20);
        pq.insert(15);

        StdOut.println("Max: " + pq.max());
        StdOut.println("Các phần tử được xóa theo thứ tự giảm dần:");
        while (!pq.isEmpty()) {
            StdOut.print(pq.delMax() + " ");
        }
        StdOut.println();
    }
}
