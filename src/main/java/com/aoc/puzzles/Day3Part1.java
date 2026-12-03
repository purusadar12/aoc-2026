package com.aoc.puzzles;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Day3Part1 {
    public static void main(String[] args) throws Exception{
        Day3Part1 day3 = new Day3Part1();
        //1 squares
        day3.getCount(FileUtility.readFile("day3/Day3-input1.txt"));
        day3.getCount(FileUtility.readFile("day3/Day3-input2.txt"));
        day3.getCount(FileUtility.readFile("day3/Day3-input3.txt"));
        day3.getCount(FileUtility.readFile("day3/Day3-input4.txt"));
        // two squares
        System.out.println("--------------------Two squares---------------------");
        day3.getCount(FileUtility.readFile("day3/Day3-input5.txt"));
        day3.getCount(FileUtility.readFile("day3/Day3-input6.txt"));
        day3.getCount(FileUtility.readFile("day3/Day3-input7.txt"));
        day3.getCount(FileUtility.readFile("day3/Day3-input8.txt"));
        // five squares
        System.out.println("--------------------five squares---------------------");
        day3.getCount(FileUtility.readFile("day3/Day3-input9.txt"));

        // Thirty squares
        System.out.println("--------------------thirty squares---------------------");
        day3.getCount(FileUtility.readFile("day3/Day3-input10.txt"));

        // Puzzle
        System.out.println("--------------------find squares---------------------");
        day3.getCount(FileUtility.readFile("day3/Day3-input.txt"));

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
            int row = pos[0];
            int col = pos[1];

            for(int j = col +1; j < grid[row].length; j++){
                if(grid[row][j] == '#'){
                    int nextCol = j;
                    int nextRow = row+ (j-col);

                    if(nextRow < grid.length && nextCol < grid[nextRow].length && grid[nextRow][nextCol] == '#' && grid[nextRow][col] == '#'){
                        System.out.println("Found square with corners: (" + row + "," + col + "), (" + row + "," + nextCol + "), (" + nextRow + "," + col + "), (" + nextRow + "," + nextCol + ")");
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
