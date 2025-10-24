package edu.princeton.cs.algs4.BTSort2;

public class PriorityQueue {
    private int[] heap;
    private int size;

    public PriorityQueue(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    private void ensureCapacity() {
        if (size >= heap.length) {
            int[] newHeap = new int[heap.length * 2];
            System.arraycopy(heap, 0, newHeap, 0, heap.length);
            heap = newHeap;
        }
    }

    public void insert(int x) {
        ensureCapacity();
        heap[size++] = x;
        buildHeap();
    }

    public int deleteMax() {
        if (size == 0) throw new IllegalStateException("Heap rỗng!");
        int max = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapify(0);
        return max;
    }

    private void buildHeap() {
        for (int i = size / 2 - 1; i >= 0; i--) {
            heapify(i);
        }
    }

    private void heapify(int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < size && heap[left] > heap[largest]) largest = left;
        if (right < size && heap[right] > heap[largest]) largest = right;

        if (largest != i) {
            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;
            heapify(largest);
        }
    }
}
