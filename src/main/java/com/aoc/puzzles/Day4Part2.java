package com.aoc.puzzles;

import java.util.Arrays;

public class Day4Part2 {

    public static void main(String[] args) throws Exception {
        Day4Part2 day4Part2 = new Day4Part2();
        // answer 3
        System.out.println(day4Part2.shortestMatchingString("rgbrgbrgbr"));
       // answer 2
        System.out.println(day4Part2.shortestMatchingString("?rv"));
        //answer 5
        System.out.println(day4Part2.shortestMatchingString("o??v???y"));
        //answer 4
        System.out.println(day4Part2.shortestMatchingString("??bg?v??"));
        //answer 1
        System.out.println(day4Part2.shortestMatchingString("??b?????"));
        //answer 1
        System.out.println(day4Part2.shortestMatchingString("???"));
        //answer 2
        System.out.println(day4Part2.shortestMatchingString("??g??y?"));

        //Actual input
        StringBuilder barcode = new StringBuilder();
        for(String str: FileUtility.readFile("day4/day4.txt")){
            barcode.append(str);
        }
        System.out.println(day4Part2.shortestMatchingString(barcode.toString()));
    }

    private int shortestMatchingString(String s){
        char[] sArray = s.toCharArray();
        int length = sArray.length;
        boolean valid = false;

        for(int i = 1; i<length; i++){
            char[] sub = Arrays.copyOfRange(sArray, 0, i);

            for(int j=0; j<length; j++){
                int pos = j%i;

                if(sArray[j] =='?') {
                    valid = true;
                    continue;
                }

                if(sub[pos] == '?' && sArray[j] !='?'){
                    //replace ? with actual char
                    sub[pos] = sArray[j];
                    valid= true;
                }else if(sub[pos] == sArray[j]){
                    valid= true;
                }else{
                    valid = false;
                }
                if(!valid) break;
            }
            if (valid) return sub.length;
        }
        return 0;
    }

}
