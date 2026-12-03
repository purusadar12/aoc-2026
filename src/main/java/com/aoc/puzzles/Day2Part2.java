package com.aoc.puzzles;

import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Day2Part2 {
    public static void main(String[] args) throws Exception{
        Day2Part2 day2Part2 = new Day2Part2();
        List<String> lines4 = FileUtility.readFile("day2/day2-sample4.txt");
        day2Part2.count(day2Part2.sort(lines4.get(0)));

        List<String> lines5 = FileUtility.readFile("day2/day2-sample5.txt");
        day2Part2.count(day2Part2.sort(lines5.get(0)));

        List<String> lines6 = FileUtility.readFile("day2/day2-sample6.txt");
        day2Part2.count(day2Part2.sort(lines6.get(0)));

        List<String> lines7 = FileUtility.readFile("day2/day2-sample7.txt");
        day2Part2.count(day2Part2.sort(lines7.get(0)));

        List<String> lines8 = FileUtility.readFile("day2/day2.txt");
        day2Part2.count(day2Part2.sort(lines8.get(0)));
    }

    private String sort(String input){
        char[] program = input.toCharArray();
        System.out.println("Input : " + input);
        int[] count = new int[26];
        for(char c: program){
//            System.out.println("Current char: " + c + " adding at:" + (c -'a'));
            count[(c -'a')]++;
        }
        System.out.println("array : " + count);
        StringBuilder sb = new StringBuilder();
        for(char b : "rvbgyo".toCharArray()){
            sb.append(String.valueOf(b).repeat(count[(b -'a')]));
        }
        System.out.println("Sorted input: " + sb.toString());
        return sb.toString();
    }
    private void count(String input){
        char[] program = input.toCharArray();
        System.out.println("Input length: " + input.length());
        String s = "roygbv";
        int currentIndex = 1;
        int count = 0;
        for(char c: program){

            int i = s.indexOf(c)+1;
// roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
            if(i == currentIndex){
                count = count+6;
            }else if (i< currentIndex){
                count = count + (i)+(6-currentIndex);
            }else{
                count = count + (i-currentIndex);
            }
//            System.out.println("Current char: " + c + " Current index: " + currentIndex + " New index: " + i + " Count: " + count);
            currentIndex = i;
        }
        System.out.println(count);
    }
}
