package edu.hitsz.dao;

public class ScoreEntry implements Comparable<ScoreEntry>{
    private String playerName;
    private int score;
    private String time;

    public ScoreEntry(String playerName, int score, String time) {
        this.playerName = playerName;
        this.score = score;
        this.time = time;
    }

    public ScoreEntry(int score, String time) {
        this.playerName = "Default Player";
        this.score = score;
        this.time = time;
    }

    @Override
    public int compareTo(ScoreEntry o) {
        int ret = Integer.compare(score, o.score);
        if(ret != 0) return ret;
        else return time.compareTo(o.time);
    }

    @Override
    public String toString() {
        return playerName +
                "," + score +
                "," + time + '\n';

    }

    public int getScore() {
        return score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getTime() {
        return time;
    }
}
