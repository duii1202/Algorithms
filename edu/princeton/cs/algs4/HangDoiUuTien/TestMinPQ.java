package edu.princeton.cs.algs4.HangDoiUuTien;

import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.StdOut;

public class TestMinPQ {
    public static void main(String[] args) {
        MinPQ<Integer> pq = new MinPQ<>();

        pq.insert(10);
        pq.insert(4);
        pq.insert(7);
        pq.insert(20);
        pq.insert(15);

        StdOut.println("Min: " + pq.min());
        StdOut.println("Các phần tử được xóa theo thứ tự tăng dần:");
        while (!pq.isEmpty()) {
            StdOut.print(pq.delMin() + " ");
        }
        StdOut.println();
    }
}
