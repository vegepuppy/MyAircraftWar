package edu.hitsz.dao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.LinkedList;
import java.util.List;

public class ScoreFileDAO implements ScoreDAO{

    public static final Path FILEPATH = Paths.get("src/resources/scoreEntry");

    public ScoreFileDAO() {
    }

    @Override
    public List<ScoreEntry> getAllEntries() {
        List<ScoreEntry> res = new LinkedList<>();
        try{
            List<String> lines = Files.readAllLines(FILEPATH);
            for(String line : lines){
                String[] parts = line.split(",");
                res.add(new ScoreEntry(parts[0], Integer.parseInt(parts[1]), parts[2]));
            }
        }catch(Exception e){
            System.out.println("Error reading file");
        }
        return res;
    }

    @Override
    public void doAdd(ScoreEntry s) {
        String line = s.toString();
        try {
            Files.write(FILEPATH,line.getBytes(),  StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }

    @Override
    public void doDelete() {

    }
}
