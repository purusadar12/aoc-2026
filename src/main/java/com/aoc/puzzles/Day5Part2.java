package com.aoc.puzzles;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class Day5Part2 {
    static final int MAX = 9999;

    static int applyButton(int n, String button) {

        int result;

        // Append digit: [A]
        if (button.matches("\\d+")) {
            int digit = Integer.parseInt(button);

            if (n == 0) {
                result = digit;
            } else {
                result = n * 10 + digit;
            }
        }

        // Multiply: [*A]
        else if (button.startsWith("*")) {
            int factor = Integer.parseInt(button.substring(1));

            // Avoid overflow and enforce 4-digit limit
            if (n != 0 && factor > MAX / n) {
                return n;
            }

            result = n * factor;
        }

        // Divide: [/A]
        else if (button.startsWith("/")) {
            int divisor = Integer.parseInt(button.substring(1));
            result = n / divisor;
        }

        // Replace digits: [A->B]
        else if (button.contains("->")) {
            String[] parts = button.split("->");

            char a = parts[0].charAt(0);
            char b = parts[1].charAt(0);

            result = Integer.parseInt(
                    String.valueOf(n).replace(a, b)
            );
        }

        // Octal conversion: [oct]
        else if (button.equals("oct")) {
            result = Integer.parseInt(
                    Integer.toOctalString(n)
            );
        }

        // Backspace: [bksp]
        else if (button.equals("bksp")) {
            result = n / 10;
        }

        else {
            throw new IllegalArgumentException(
                    "Unknown button: " + button
            );
        }

        // If result exceeds 4 digits, button does nothing
        return result > MAX ? n : result;
    }

    static long solve(String input) {

        String[] buttons = input.trim()
                .replace("[", "")
                .replace("]", "")
                .split("\\s+");

        // All numbers we have visited
        Set<Integer> visited = new HashSet<>();

        // Numbers waiting to be explored
        Queue<Integer> queue = new LinkedList<>();

        // Starting number
        visited.add(0);
        queue.add(0);

        // BFS
        while (!queue.isEmpty()) {

            int current = queue.poll();

            for (String button : buttons) {

                int next = applyButton(current, button);

                // Only explore new numbers
                if (!visited.contains(next)) {

                    visited.add(next);
                    queue.add(next);
                }
            }
        }

        // Calculate sum of all reachable numbers
        long sum = 0;

        for (int value : visited) {
            sum += value;
        }

        return sum;
    }

    public static void main(String[] args) throws Exception {

//        String input = Files.readString(
//                Path.of("input.txt")
//        );

        System.out.println("Answer: " + solve("[9] [*9] [/2] [1->9] [oct] [bksp]"));
        System.out.println("Answer: " + solve("[1->9] [0->7] [bksp] [*6] [*9] [9] [2] [oct] [/3]"));
    }
}
