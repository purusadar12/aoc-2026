package com.aoc.puzzles;

import java.util.*;

public class Day6Part1 {
    public Set<String> cornerNodes = new HashSet<>();
    public Set<String> perimeterNodes = new HashSet<>();

    public static void main(String[] args) throws Exception{
        Day6Part1 day6Part1 = new Day6Part1();
//        List<String> lines =  FileUtility.readFile("day6/sample.txt");
        List<String> lines =  FileUtility.readFile("day6/input.txt");
        Map<String, Set<String>> grid =  day6Part1.createMap(lines);
        System.out.println("grid: " + grid);
        day6Part1.findCornerNodes(grid);
        System.out.println("cornernodes: " + day6Part1.cornerNodes);
        System.out.println("perimeternodes: size :" + day6Part1.perimeterNodes.size() + ":" + day6Part1.perimeterNodes );
        day6Part1.createGrid(grid);
    }

    private Map<String, Set<String>> createMap(List<String> lines){
        Map<String, Set<String>> map = new HashMap<>();
        for(String line: lines){
            String[] parts = line.split("-");
            String[] conn = parts[1].split(",");
            Set<String> list = new HashSet<>();
            for(String s: conn){
                list.add(s);
                Set<String> s1 = map.getOrDefault(s, new HashSet<>());
                s1.add(parts[0]);
                map.put(s, s1);
            }
            Set<String> list1 = map.getOrDefault(parts[0], new HashSet<>());
            list1.addAll(list);
            map.put(parts[0], list1);
        }
        return map;

    }

    private void findCornerNodes(Map<String, Set<String>> grid){
        for(Map.Entry<String, Set<String>> entry : grid.entrySet()){
            if(entry.getValue().size() == 2){
                cornerNodes.add(entry.getKey());
            }else if(entry.getValue().size()<=3){
                perimeterNodes.add(entry.getKey());
            }
        }
    }

    private void createGrid(Map<String, Set<String>> map){
        //Create Borders
        int gridSize = (int) Math.sqrt(map.size() );
        String[][] grid = new String[gridSize][gridSize];

        grid[0][0] = cornerNodes.stream().findFirst().get();

        //Populate first row
        for(int j=1; j<gridSize; j++){
            String prev = grid[0][j-1];

            grid[0][j] = getPerimterNode(map.get(prev));
            removeAssociation(map, grid[0][j], prev );
            removeAssociation(map, prev, grid[0][j] );
        }


        //create grid
        for(int i =1; i< gridSize; i++){
            for(int j=0; j<gridSize; j++){
                System.out.println("i:"+i+" j:" + j + "prev:" + String.valueOf(grid[i-1][j]));
               String yNode =  getPrevYNode(grid[i-1][j], map);
                grid[i][j]= yNode;
                //remove Y association
                removeAssociation(map, grid[i-1][j], yNode );
                removeAssociation(map, yNode, grid[i-1][j] );

                //remove x association
                if(j>0) {
                    removeAssociation(map, grid[i][j - 1], grid[i][j]);
                    removeAssociation(map, grid[i][j], grid[i][j - 1]);
                }
            }
        }
        System.out.println(grid);
        System.out.println("Center node: " + grid[gridSize/2][gridSize/2]);
    }

    private void removeAssociation(Map<String, Set<String>> map, String from, String to){
        map.get(from).remove(to);
        if(map.get(from).isEmpty()){
            map.remove(from);
        }
    }

    private String getPerimterNode(Set<String> set){
        for(String s : set){
            if(perimeterNodes.contains(s)){
                return s;
            }
        }
        for(String s : set){
            if(cornerNodes.contains(s)){
                return s;
            }
        }
        return null;
    }

    private String getPrevYNode(String node, Map<String, Set<String>> map){
        System.out.println("Node: " + node + " size:" + map.get(node)==null? "NULL":map.get(node).size());
        return map.get(node).stream().findFirst().get();
    }
}
