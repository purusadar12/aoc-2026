package com.aoc.puzzles;

import java.util.List;

public class Day4Part1 {
    public static void main(String[] args) throws Exception{
        Day4Part1 day4Part1 = new Day4Part1();
        // answer 3
        System.out.println(day4Part1.backTRack("rgbrgbrgbr", "r", 0));
        // answer 2
        System.out.println(day4Part1.backTRack("?rv", "?", 0));
        //answer 5
        System.out.println(day4Part1.backTRack("o??v???y", "o", 0));
        //answer 4
        System.out.println(day4Part1.backTRack("??bg?v??", "?", 0));
        //a nswer 1
        System.out.println(day4Part1.backTRack("??b?????", "?", 0));
        //a nswer 1
        System.out.println(day4Part1.backTRack("???", "?", 0));
        //answer 2
        System.out.println(day4Part1.backTRack("??g??y?", "?", 0));


        List<String> strs = FileUtility.readFile("day4/day4.txt");
        int count = 0;
        for(String str: strs){
            int c =0;
            c = day4Part1.backTRack(str, str.substring(0,1), 0);

            count = count + c;
            System.out.println("String: " + str + " count:" + c + " total count:" + count);
        }
        System.out.println("Total count: " + count);

    }


    private int backTRack(String s1, String s2, int index){
        if(index == s1.length()){
            System.out.println("repeating string:" + s2);
            return s2.length();
        }
//        int factor = (s1.length()/s2.length());
//        if(s1.length()% s2.length() != 0){
//            factor++;
//        }
        int s2Index = index % s2.length();
        if(s1.charAt(index)!= '?' && s2.charAt(s2Index) == '?') {
            StringBuilder sb = new StringBuilder(s2);
            sb.setCharAt(s2Index, s1.charAt(index));
            s2 = sb.toString();
        }

        if(s1.charAt(index) == s2.charAt(s2Index) || s1.charAt(index) == '?') {
            return backTRack(s1, s2, index + 1);
        }else{
            s2 = s1.substring(0, s2.length()+1);
            return backTRack(s1, s2, 0);
        }
    }
}
