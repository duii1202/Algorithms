package edu.princeton.cs.algs4.StackAndQueue;

import java.util.*;

public class EqualStacks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();
        Stack<Integer> s3 = new Stack<>();

        int[] arr1 = new int[n1];
        int[] arr2 = new int[n2];
        int[] arr3 = new int[n3];

        for (int i = 0; i < n1; i++) arr1[i] = sc.nextInt();
        for (int i = 0; i < n2; i++) arr2[i] = sc.nextInt();
        for (int i = 0; i < n3; i++) arr3[i] = sc.nextInt();

        // Push from bottom to top (reverse order)
        for (int i = n1 - 1; i >= 0; i--) s1.push(arr1[i]);
        for (int i = n2 - 1; i >= 0; i--) s2.push(arr2[i]);
        for (int i = n3 - 1; i >= 0; i--) s3.push(arr3[i]);

        int sum1 = Arrays.stream(arr1).sum();
        int sum2 = Arrays.stream(arr2).sum();
        int sum3 = Arrays.stream(arr3).sum();

        while (true) {
            // If any stack empty → 0
            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
                System.out.println(0);
                return;
            }

            // All equal → done
            if (sum1 == sum2 && sum2 == sum3) {
                System.out.println(sum1);
                return;
            }

            // Remove from the tallest stack
            if (sum1 >= sum2 && sum1 >= sum3) sum1 -= s1.pop();
            else if (sum2 >= sum1 && sum2 >= sum3) sum2 -= s2.pop();
            else sum3 -= s3.pop();
        }
    }
}

