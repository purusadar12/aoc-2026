package com.aoc.puzzles;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Day1Part1 {
    public static void main(String[] args) throws Exception{

        Day1Part1 day1 = new Day1Part1();
        System.out.println("test");
                List<String> list = FileUtility.readFile("day1/Day1-sample.txt");
//        List<String> list = FileUtility.readFile("day1/Day1.txt");

        Map<Integer, Integer> map = new HashMap<>();
        for(String s : list){
            int i = Integer.parseInt(s);
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            pq.offer(new int[]{entry.getKey(), entry.getValue()});
        }
        long l =1l;
        for(int i=0; i<3 && !pq.isEmpty(); i++){
            int[] top = pq.poll();
            System.out.println("Top " + (i+1) + ": " + top[0] + " with count: " + top[1]);
            l *= top[0];
            System.out.println("Current product: " + l + " i=" + i);
        }
    }
}
