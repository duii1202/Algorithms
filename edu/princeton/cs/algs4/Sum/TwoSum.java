package edu.princeton.cs.algs4.Sum;

import edu.princeton.cs.algs4.StdIn;

import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        while(!StdIn.isEmpty()) {
            int num = StdIn.readInt();
            int otherNum = - num;
            if (!map.containsKey(otherNum)) {
                map.put(otherNum, num);
            }
        }
    }
}
