package com.aoc.puzzles;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Day3Part2 {
    public static void main(String[] args) throws Exception{
        Day3Part2 day3 = new Day3Part2();
        //1 squares
        day3.getCount(FileUtility.readFile("day3/part2/input1.txt"));
        day3.getCount(FileUtility.readFile("day3/part2/input2.txt"));
        day3.getCount(FileUtility.readFile("day3/part2/input3.txt"));
        //6 squares
        day3.getCount(FileUtility.readFile("day3/part2/input4.txt"));
        day3.getCount(FileUtility.readFile("day3/part2/input5.txt"));
        //5 squares
        day3.getCount(FileUtility.readFile("day3/part2/input6.txt"));
        // 196 squares
        day3.getCount(FileUtility.readFile("day3/part2/input7.txt"));
        //actual input
        day3.getCount(FileUtility.readFile("day3/day3-input.txt"));

    }

    public void getCount(List<String> list) {
        char[][] grid = convertToGrid(list);
        Queue<int[]> queue = createQueue(grid);
        int count = squares(grid, queue);
        System.out.println("Count of squares: " + count);
    }

    public char[][] convertToGrid(List<String> list) {
        int rows = list.size();
        int cols = list.get(0).length();
        char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            grid[i] = list.get(i).toCharArray();
        }
        return grid;
    }

    public Queue<int[]> createQueue(char[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        for(int i = 0;i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '#') {
                    queue.offer(new int[]{i, j});
                }
            }
        }
        System.out.println("Queue size: " + queue.size() + " with positions: " + queue.toString());
        return queue;
    }

    public int squares(char[][] grid, Queue<int[]> queue){
        int count = 0;

        while(!queue.isEmpty()) {
            int[] pos = queue.poll();
            int ax = pos[0];
            int ay = pos[1];

            for (int i = ax; i < grid.length; i++) {
                for (int j = ay+1; j < grid[i].length; j++) {
                    if(grid[i][j] == '#'){
                        int distX = i - ax;
                        int distY = j - ay;

                        int cx = ax + distY;
                        int cy = ay - distX;

                        int dx = i + distY;
                        int dy = j - distX;

                        if(cx >= 0 && cx < grid.length && cy >= 0 && cy < grid[0].length &&
                                dx >= 0 && dx < grid.length && dy >= 0 && dy < grid[0].length &&
                                grid[cx][cy] == '#' && grid[dx][dy] == '#') {
//                            System.out.println("Checking square with corners: (" + ax + ", " + ay + "), (" + i + ", " + j + "), (" + cx + ", " + cy + "), (" + dx + ", " + dy + ")");
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
}
