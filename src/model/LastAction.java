package model;

public class LastAction {
    private Team team;
    private String lastAction;
    private int pointVal;

    LastAction(Team team, String lastAct, int points) {
        this.team = team;
        this.lastAction = lastAct;
        this.pointVal = points;
    }

    public Team getTeam() {return team;}
    public String getlastActionString() {return lastAction;}
    public int getPointVal() {return pointVal;}
}
