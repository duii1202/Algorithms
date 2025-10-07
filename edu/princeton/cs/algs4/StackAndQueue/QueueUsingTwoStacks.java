package edu.princeton.cs.algs4.StackAndQueue;

import edu.princeton.cs.algs4.Stack;

import java.util.Scanner;

public class QueueUsingTwoStacks {
    private Stack<Integer> stackNewest = new Stack<>();
    private Stack<Integer> stackOldest = new Stack<>();

    public void enqueue(int value) {
        stackNewest.push(value);
    }

    public void shiftStacks() {
        if (stackOldest.isEmpty()) {
            while (!stackNewest.isEmpty()) {
                stackOldest.push(stackNewest.pop());
            }
        }
    }

    public void dequeue() {
        shiftStacks();
        if (!stackOldest.isEmpty()) {
            stackOldest.pop();
        }
    }

    public void print() {
        shiftStacks();
        if (!stackOldest.isEmpty()) {
            System.out.println(stackOldest.peek());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        QueueUsingTwoStacks queue = new QueueUsingTwoStacks();

        for (int i = 0; i < q; i++) {
            int type = sc.nextInt();
            switch (type) {
                case 1: // enqueue
                    int value = sc.nextInt();
                    queue.enqueue(value);
                    break;
                case 2: // dequeue
                    queue.dequeue();
                    break;
                case 3: // print
                    queue.print();
                    break;
            }
        }
        sc.close();
    }
}
