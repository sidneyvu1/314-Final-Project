# App Purpose 

The purpose of this App is to keep score of a football game. It offers customizable team names, easy to manage scorekeeping, and clear and undo functions.  

# How to Build/Run

Ensure that you are in the Final_Project Directory and enter the below terminal command to compile. Locate your JavaFX lib file and copy its path into the command below.
    
    javac --module-path "<path-to-javafx>/lib" --add-modules javafx.controls,javafx.fxml -d bin -sourcepath src src\app\App.java

Then to run enter this into the terminal with the same JavaFX lib path.
    
    java --module-path "<path-to-javafx>/lib" --add-modules javafx.controls,javafx.fxml -cp "bin;resources" app.App

# Model API Summary 

Our model includes a `Game`, `LastAction`, and  `Team` objects.

### Game Model 

- **Parameters**
```
    private Team home;                          //Team Object to store the home team
    private Team away;                          //Team Object to store the away team

    private int timeRemaining = 900;            //timer parameter to keep track of the time on the clock 
    private boolean isRunning = false;          //timer parameter to keep track if time is running 
    
    private String lastAction;                  //lastAction String object for the lastAction string on the board 
    private Stack<LastAction> actionHistory;    //Stack of lastAction objects for undoActionLogic 
```
- **Methods**
```
    public Game() 
    public void nameUpd(Team targetTeam, String newName)
    public void scoreUpd(Team targetTeam, int points) 
    public void setLastAction(Team targetTeam, int points) 
    public void undoLastAction()
    public void clear() 
    public void decrementTime() 
    public void setRunning(boolean val)
    public void resetTime() 
    public int gettimeLeft() 
    public boolean getisRunning() 
    public Team getHome()
    public Team getAway()
    public String getLastAction()
```

### Team Model 

- **Parameters**
```
    private String name;    //Name of Team
    private int score;      //score of Team
```
- **Methods**
```
    public Team(String name) 
    public void updateScore(int points)
    public void updateName(String name) 
    public void reset() 
    public int getScore() 
    public String getName()
```

### LastAction Model 

- **Parameters**
```
    private Team team;              //Team that got the previous points 
    private String lastAction;      //String of the lastAction for the label updates
    private int pointVal;           //Added points of previous action 
```
- **Methods**
```
    public Team(String name) 
    public void updateScore(int points)
    public void updateName(String name) 
    public void reset() 
    public int getScore() 
    public String getName()
```

## Running Model Texts

Navigate to the `src\model` directory and run the command below.

    java -ea .\ScoreboardTests.java  

The -ea enables assert lines. 

# Known Limitations

The windows do not dynamically size the components as the window size changes 