package com.aoc.puzzles;

import java.util.List;

public class Day2Part1 {
    public static void main(String[] args) throws Exception{
        Day2Part1 day2Part1 = new Day2Part1();
        List<String> lines1 = FileUtility.readFile("day2/day2-sample1.txt");
        day2Part1.count(lines1.get(0));

        List<String> lines2 = FileUtility.readFile("day2/day2-sample2.txt");
        day2Part1.count(lines2.get(0));

        List<String> lines3= FileUtility.readFile("day2/day2-sample3.txt");
        day2Part1.count(lines3.get(0));

        List<String> lines4= FileUtility.readFile("day2/day2.txt");
        day2Part1.count(lines4.get(0));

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
            System.out.println("Current char: " + c + " Current index: " + currentIndex + " New index: " + i + " Count: " + count);
            currentIndex = i;
        }
        System.out.println(count);
    }
}
