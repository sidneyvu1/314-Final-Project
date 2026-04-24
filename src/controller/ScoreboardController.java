package controller;

import javax.swing.JOptionPane;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Label;
import model.Game;

public class ScoreboardController {
    @FXML private Label scoreHome;
    @FXML private Label scoreAway;
    @FXML private Label awayTeamName;
    @FXML private Label homeTeamName;
    @FXML private Label lastAction;
    @FXML private Label timerLabel;

    @FXML private RadioButton homeRadioButton;
    @FXML private RadioButton awayRadioButton;

    @FXML private Button timerButton;
    private Timeline timer;

    private Game game = new Game();
    private ScoreboardController displayController;

    public void setDisplayController(ScoreboardController dc) {
        this.displayController = dc;
        this.displayController.game = game;
    }

    @FXML
    public void updateTeamName(ActionEvent event) {
        Button buttonPressed = (Button) event.getSource();
        String id = buttonPressed.getId();

        String newName = JOptionPane.showInputDialog("Enter the new team name:");
        if (newName == null) return;
        while (newName.isEmpty() || newName.isBlank()) {
            newName = JOptionPane.showInputDialog("Invalid name. Enter the new team name:");
        }

        if (id.equals("updateAwayName")) {
            game.nameUpd(game.getAway(), newName);
        }
        else if(id.equals("updateHomeName")) {
            game.nameUpd(game.getHome(), newName);
        }
        displayController.updateScoreboard();
        updateScoreboard();
    }
    
    private void updateScoreboard() {
        scoreHome.setText(String.valueOf(game.getHome().getScore()));
        scoreAway.setText(String.valueOf(game.getAway().getScore()));
        homeTeamName.setText(String.valueOf(game.getHome().getName()));
        awayTeamName.setText(String.valueOf(game.getAway().getName()));
        lastAction.setText(game.getLastAction());
        int timeLeft = game.gettimeLeft();
        timerLabel.setText( String.format("%02d:%02d", timeLeft / 60, timeLeft % 60));
    }
    @FXML
    public void addPoint(ActionEvent event) {
        Button buttonPressed = (Button) event.getSource();
        String id = buttonPressed.getId();

        int points = 0;

        if (id.equals("touchdown")) { points = 6;}
        else if (id.equals("fieldGoal")) { points = 3;}
        else if (id.equals("safetyPoint")) { points = 2;}
        else if (id.equals("extraPoint")) { points = 1;}

        if (homeRadioButton.isSelected()) {
            game.scoreUpd(game.getHome(), points);
        }
        else {
            game.scoreUpd(game.getAway(), points);
        }
        displayController.updateScoreboard();
        updateScoreboard();
    }

    @FXML
    public void undoLastAction(ActionEvent event) {
        game.undoLastAction();
        updateScoreboard();
        displayController.updateScoreboard();
    }
    
    @FXML
    public void clearGame(ActionEvent event) {
        game.clear();
        displayController.updateScoreboard();
        updateScoreboard();
    }
    
    private void initTimer() {
        timer = new Timeline(new KeyFrame(javafx.util.Duration.seconds(1), e -> {
            game.decrementTime();
            int timeLeft = game.gettimeLeft();
            timerLabel.setText(String.format("%02d:%02d", timeLeft / 60, timeLeft % 60));
            displayController.timerLabel.setText(String.format("%02d:%02d", timeLeft / 60, timeLeft % 60));
            if (timeLeft <= 0) {
                timer.stop();
                game.setRunning(false);
                timerButton.setText("Start Timer");
            }
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
    }

    @FXML
    public void startStopTimer(ActionEvent event) {
        if (game.getisRunning()) {
            timer.pause();
            game.setRunning(false);
            timerButton.setText("Start Timer");
        } else {
            timer.play();
            game.setRunning(true);
            timerButton.setText("Stop Timer");
        }
    }
    
    public void initialize() {
        initTimer();
        timerLabel.setText("15:00");
    }
}
