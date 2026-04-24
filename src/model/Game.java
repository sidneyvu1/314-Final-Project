package model;

import java.util.Stack;

public class Game {
    private Team home;
    private Team away;

    private int timeRemaining = 900;
    private boolean isRunning = false;
    
    private String lastAction;
    private Stack<LastAction> actionHistory;

    public Game() {
        this.home = new Team("HOME");
        this.away = new Team("AWAY");
        this.lastAction = "LAST ACTION";
        this.actionHistory = new Stack<>();
    }

    public void nameUpd(Team targetTeam, String newName) {
        if (newName.isEmpty() || newName.isBlank()) {
            System.out.println("New Name cannot be empty or blank");
        }
        targetTeam.updateName(newName);
    }

    public void scoreUpd(Team targetTeam, int points) {
        if (points != 1 && points != 2 && points != 3 && points != 6) {System.out.println("Invalid point value"); return;}
        targetTeam.updateScore(points);
        this.setLastAction(targetTeam, points);
    }

    public void setLastAction(Team targetTeam, int points) {
        if (!lastAction.isEmpty() && !lastAction.isBlank()) {
            this.actionHistory.add(new LastAction(targetTeam, lastAction, points));
        }
        String scoreType;
        if (points == 1) {scoreType = "(EP)";}
        else if (points == 2) {scoreType = "(SP)";}
        else if (points == 3) {scoreType = "(FG)";}
        else if (points == 6) {scoreType = "(TD)";}
        else {System.out.println("Invalid Score Weight"); return;}
        this.lastAction = targetTeam.getName() + " +"+points+" "+ scoreType;
    }

    public void undoLastAction() {
        if (!actionHistory.empty()) {
            LastAction lastAct = actionHistory.pop();
            lastAction = lastAct.getlastActionString();

            lastAct.getTeam().updateScore(-1 * lastAct.getPointVal());
        }
    }

    public void clear() {
        home.reset();
        away.reset();
        this.actionHistory.clear();
        this.lastAction = "LAST ACTION";
        this.timeRemaining = 900;
    }

    public void decrementTime() { timeRemaining--; }
    public void setRunning(boolean val) { isRunning = val; }
    public void resetTime() { timeRemaining = 900; }

    public int gettimeLeft() { return timeRemaining; }
    public boolean getisRunning() { return isRunning; }
    public Team getHome() {return home;}
    public Team getAway() {return away;}
    public String getLastAction() {return lastAction;}

}
