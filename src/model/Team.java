package model;

public class Team {
    private String name;
    private int score;

    public Team(String name) {
        this.name = name;
        this.score = 0;
    }

    public void updateScore(int points) {
        score += points;
    }

    public void updateName(String name) {
        this.name = name;
    }

    public void reset() {
        this.score = 0;
    }

    public int getScore() { return score; }
    public String getName() { return name; }
}
