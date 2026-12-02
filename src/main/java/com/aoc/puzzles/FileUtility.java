package com.aoc.puzzles;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class FileUtility {
    private static final String dirPath = "src/main/resources/";

    public static List<String> readFile(String filePath) throws IOException {
        Path path = Paths.get(dirPath + filePath);
        return Files.readAllLines(path);
    }

    public static List<String> readFile(String filePath, int numberOflines) throws IOException {
        List<String> l = new ArrayList<>();
        try (Stream<String> lines = java.nio.file.Files.lines(Paths.get(filePath))) {
            lines.forEach(line -> {
                l.add(line);
                System.out.println(line);
            });
        }
        return l;
    }
}
