package app;

import controller.ScoreboardController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader controlLoader = new FXMLLoader(getClass().getResource("/view/scoreboardController.fxml"));
        Parent root = controlLoader.load();
        stage.setTitle("Scoreboard Controller");
        stage.setScene(new Scene(root));
        stage.show();

        FXMLLoader displayLoader = new FXMLLoader(getClass().getResource("/view/scoreboard.fxml"));
        Parent root2 = displayLoader.load();

        ScoreboardController controlController = controlLoader.getController();
        ScoreboardController displayController = displayLoader.getController();
        controlController.setDisplayController(displayController);

        Stage secondStage = new Stage();
        secondStage.setTitle("Scoreboard");
        secondStage.setScene(new Scene(root2));
        secondStage.setX(stage.getX());
        secondStage.setY(stage.getY());
        secondStage.show();
    }
    public static void main(String[] args) { launch(args); }
}
