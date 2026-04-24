package model;

public class ScoreboardTests {
    public static void main(String[] args) {
        Game game = new Game();
        try {
            game.nameUpd(game.getHome(), "TAMU");
            assert game.getHome().getName().equals("TAMU"): "Home name should be TAMU";

            game.nameUpd(game.getAway(), "UT");
            assert game.getAway().getName().equals("UT"): "Away name should be UT";

            game.nameUpd(game.getHome(), "");
            assert game.getHome().getName().equals("") : "empty name failed";

            game.nameUpd(game.getHome(), "TAMU");
            game.scoreUpd(game.getHome(), 6);
            assert game.getHome().getScore() == 6 && game.getLastAction().equals("TAMU +6 (TD)"): "scoreupd error";

            game.scoreUpd(game.getHome(), 1);
            assert game.getLastAction().equals("TAMU +1 (EP)") : "PAT failed";

            game.scoreUpd(game.getHome(), 3);
            assert game.getLastAction().equals("TAMU +3 (FG)") : "FG failed";

            game.scoreUpd(game.getHome(), 2);
            assert game.getLastAction().equals("TAMU +2 (SP)") : "SP failed";
            
            //Unhappy Scores
            game.scoreUpd(game.getHome(), -6);
            System.out.println("negative points score: " + game.getHome().getScore());
            System.out.println("negative points lastAction: " + game.getLastAction());
            game.clear();

            game.scoreUpd(game.getHome(), 0);
            System.out.println("zero points lastAction: " + game.getLastAction());
            game.clear();

            game.scoreUpd(game.getHome(), 99);
            assert game.getHome().getScore() == 0 && game.getLastAction().equals("LAST ACTION") : "invalid points should be rejected";
            game.clear();

            game.scoreUpd(game.getHome(), 6);
            game.undoLastAction();
            game.undoLastAction(); 
            game.undoLastAction(); 
            assert game.getHome().getScore() == 0 : "over-undo failed";
            
            game.scoreUpd(game.getHome(), 6);
            game.scoreUpd(game.getHome(), 3);
            game.scoreUpd(game.getHome(), 1);
            game.scoreUpd(game.getHome(), 1);
            game.undoLastAction();
            assert game.getHome().getScore() == 10 && game.getLastAction().equals("TAMU +1 (EP)"):" Score should be 0";

            game.scoreUpd(game.getAway(), 6);
            game.clear();
            assert game.getAway().getScore() == 0 && game.getHome().getScore() == 0 && game.getLastAction().equals("LAST ACTION"):"scores should be 0";

            game.clear();
            game.undoLastAction();
            assert game.getLastAction().equals("LAST ACTION") : "undo on empty failed";
            game.clear();

            game.scoreUpd(game.getHome(), 6);
            game.undoLastAction();
            game.undoLastAction(); 
            game.undoLastAction(); 
            assert game.getHome().getScore() == 0 : "over-undo failed";

            System.out.println("All tests PASS");
        } catch (Throwable t)  {
            System.out.println("FAIL: " + t.getMessage());
        }
    }
}
