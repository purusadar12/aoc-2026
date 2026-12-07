package com.aoc.puzzles;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5Part1 {
    private static String reg = "\\d+";

    public static void main(String[] args) {
        Day5Part1 day5Part1= new Day5Part1();
//        List<String> s = day5Part1.createSequence("[9] [*9] [/2] [1->9] [oct] [bksp]");
        List<String> s = day5Part1.createSequence( "[1->9] [0->7] [bksp] [*6] [*9] [9] [2] [oct] [/3]");
        System.out.println(s);
        List<List<String>> result = day5Part1.permutate(s);
        Set<Long> sums = new HashSet<>();
        long sum = 0l;
        int count =0;
        for(List<String> list : result){
            long sum1 = day5Part1.sum(list);
            if(!sums.contains(sum1)){
                sum = sum + sum1;
                sums.add(sum1);
                System.out.println(count++ + " :"  + "list: " +list + " sum:" + sum1 + " -- total:" + sum);
            }
        }

    }

    public long sum(List<String> r){
        long sum =0l;
            for(String s1: r) {
                sum = calc(sum, s1);
            }
            return sum;
    }

    private List<List<String>> permutate(List<String> s){
        List<List<String>> result = new ArrayList<>();
        for(int i=0; i<s.size(); i++){
            result.add(List.of(s.get(i)));

            for(int j=0; j<s.size(); j++){
                result.add(List.of(s.get(i),s.get(j)));
                for(int k=0; k<s.size(); k++){
                    result.add(List.of(s.get(i),s.get(j), s.get(k)));
                }
            }
        }
        System.out.println(result);
        return result;
    }


    private static boolean isDigit(String s){
        boolean r =false;

        if(s!= null && !s.isBlank()){
            for(char c : s.trim().toCharArray()){
                if(Character.isDigit(c)){
                    r =true;
                }else{
                    return false;
                }
            }
        }

        return r;
    }

    private long calc(long sum, String s){
        long sum1 = sum;
        if(s.equalsIgnoreCase("bksp")){
            if(sum>0){
                sum = sum/10;
            }

        }if(s.equalsIgnoreCase("oct")){
            sum = Integer.valueOf(Long.toOctalString(sum));
        }else if(s.startsWith("*")){
            if(sum>0){
                sum = sum * Integer.valueOf(s.substring(s.indexOf("*")+1, s.length()));
            }
        }else if(s.startsWith("/")){
            if(sum>0){
                sum = sum / Integer.valueOf(s.substring(s.indexOf("/")+1, s.length()));
            }
        } else if(s.contains("->")){
            String[] parts = s.split("->");
            String s2 = String.valueOf(sum).replace(parts[0], parts[1]);
            sum = Integer.valueOf(s2);
        }else if(s.matches("\\d+")){
            sum = Integer.valueOf(String.valueOf(sum) + s.trim());
        }
        return sum;
    }

    private List<String> createSequence(String s){
        int len = s.length();
        List<String> q = new ArrayList<>();
        String[] strs = s.split("\\s+");
        for(String s1: strs){
            String sub = s1.substring(s1.indexOf("[")+1, s1.indexOf(']'));
            q.add(sub);
        }
        return q;
    }
}
