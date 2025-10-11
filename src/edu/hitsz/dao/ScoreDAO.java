package edu.hitsz.dao;

import java.util.List;

public interface ScoreDAO {
    List<ScoreEntry> getAllEntries();
    void doAdd(ScoreEntry s);
    void doDelete();
}
