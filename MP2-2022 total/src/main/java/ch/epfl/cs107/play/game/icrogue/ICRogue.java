package ch.epfl.cs107.play.game.icrogue;

import ch.epfl.cs107.play.game.areagame.AreaGame;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.icrogue.actor.*;

import ch.epfl.cs107.play.game.icrogue.pauses.GameInPause;
import ch.epfl.cs107.play.game.icrogue.pauses.GameOverPause;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.area.level0.Level0;
import ch.epfl.cs107.play.game.icrogue.pauses.WinPause;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

public class ICRogue extends AreaGame {
    public final static float CAMERA_SCALE_FACTOR = 11.f;
    private ICRoguePlayer player;
    private HPBar hpBar;
    private Level0 currentLevel;
    private CoinCounter coinCounter;

    GameOverPause gameOverMenu = new GameOverPause();
    WinPause winPause = new WinPause();

    /**
     * Add all the areas
     */
    private void initLevel(){
        currentLevel = new Level0(); // Cree un nouveau niveau
        currentLevel.addAreas(this); // Enregistre les aires de ce niveau
        setCurrentArea(currentLevel.getFirstRoom(), true);
        player = new ICRoguePlayer(getCurrentArea(), Orientation.DOWN, new DiscreteCoordinates(1,1),"zelda/player");
        hpBar = new HPBar(new Vector(0,9.5f),player,1.5f,0.5f); // Initialise la barre d'hp
        coinCounter = new CoinCounter(new Vector(8,9), player,2,1);
        player.enterArea(getCurrentArea(),new DiscreteCoordinates(1,1));

        GameInPause pause = new GameInPause();
        setPauseMenu(pause);

    }



    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            initLevel();
            return true;
        }
        return false;
    }


    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        getCurrentArea().registerActor(hpBar);
        getCurrentArea().registerActor(coinCounter);

        ((ICRogueRoom)getCurrentArea()).setPlayerPosition(player.getCurrentCells().get(0));
        Keyboard keyboard= getWindow().getKeyboard();
        if(keyboard.get(Keyboard.R).isDown()){
            restart();
        }
        if(player.isTransition()){
            switchRoom(player.getConnection());
        }
        if(keyboard.get(Keyboard.M).isPressed()){
            requestPause();
        }
        if(keyboard.get(Keyboard.ESCAPE).isPressed()){
            requestResume();
        }
        if(currentLevel.isOn()){
            setPauseMenu(winPause);
            requestPause();
        }
        if(!player.isAlive()){
            setPauseMenu(gameOverMenu);
            requestPause();

        }

    }

    @Override
    public void end() {
        restart();
    }

    @Override
    public String getTitle() {
        return "ICRogue";
    }

    /**
     *  Recommence le niveau
     *  On recree un nouveau level ( methode init level )
     */
    public void restart(){
        requestResume();
        initLevel(); // Reinitialise le niveau
    }

    /**
     * change l'aire du joueur en fonction du connecteur avec lequel il interagit
     * @param connector connecteur avec lequel le joueur interagit
     */
   protected void switchRoom(Connector connector) {
        player.leaveArea(); // on supprime le joueur de l'aire actuelle
        setCurrentArea(connector.getDestinationName(), false); // la nouvelle aire est celle determine par le connecteur
        player.enterArea(getCurrentArea(), connector.getDestination()); // on met le joueur dans la nouvelle aire
        player.setTransition(false); // on arrete l'etat de transition
    }
}
