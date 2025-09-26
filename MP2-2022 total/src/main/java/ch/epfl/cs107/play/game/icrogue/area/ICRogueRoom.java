package ch.epfl.cs107.play.game.icrogue.area;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.icrogue.ICRogue;
import ch.epfl.cs107.play.game.icrogue.ICRogueBehavior;

import ch.epfl.cs107.play.game.icrogue.actor.Connector;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;

public abstract class ICRogueRoom extends Area implements Logic {
    private final String behaviorName;
    private final DiscreteCoordinates coordinates;
    private List<Connector> connectorList;
    private List<DiscreteCoordinates > connectorsCoordinates;
    private DiscreteCoordinates playerPosiition;

    ///////////////////////////////// Permet de gerer les interactions entre player et npc ////////////////////////////////////////////

    ////////////////////////////////////////////////////////////////////////////////////////////////
    private boolean inDiscussion = false;              ////////////////////////////////////////////
    private int keyDiscussion;

    private int generalMoney;                          ////////////////////////////////////////////
    public void setGeneralMoney(int money){
        generalMoney=money;
    }
    public int getGeneralMoney(){
        return generalMoney;
    } ////////////////////////////////////////////
    public void setKeyDiscussion(int key){
        keyDiscussion=key;
    }
    private boolean airBallBought = false; ////////////////////////////////////////////
    public boolean getAirBallBought(){ ////////////////////////////////////////////
        return airBallBought;
    }
    public void setAirBallBought(boolean buy){ ////////////////////////////////////////////
         airBallBought = buy;
    }
    private boolean arrowBought = false;////////////////////////////////////////////
    public boolean getArrowBought(){ ////////////////////////////////////////////
        return arrowBought;
    }
    public void setArrowBought(boolean buy){////////////////////////////////////////////
        arrowBought = buy;
    }
    private boolean skinBought = false;////////////////////////////////////////////
    public boolean getSkinBought(){////////////////////////////////////////////
        return skinBought;
    }
    public void setSkinBought(boolean buy){////////////////////////////////////////////
        skinBought = buy;
    }

    public int getKeyDiscussion(){
        return keyDiscussion;
    }////////////////////////////////////////////


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////



    public DiscreteCoordinates getCoordinates(){
        return coordinates;
    }

    public String getBehaviorName(){
        return behaviorName;
    }

    public ICRogueRoom(String behaviorName, DiscreteCoordinates roomCoordinates){
        super();
        this.behaviorName=behaviorName;
        coordinates=roomCoordinates;
    }

    /**
     * Methode permettant de fournir la position du player a un acteur qui en aurait besoin
     * @return la position actuelle du joueur
     */
    public DiscreteCoordinates getPlayerPosition(){
        return playerPosiition;
    }

    /**
     * Méthode permettant de se procurer la position du player en provenance du jeu
     * @param playerPosition
     */
    public void setPlayerPosition(DiscreteCoordinates playerPosition) {
        this.playerPosiition = playerPosition;
    }

    /**
     * Cree une piece par defaut
     * @param connectorsCoordinates coordonnées des connecteurs dans la piece
     * @param orientations liste des orientations de la connecteur
     * @param behaviorName nom de la behavior de la piece
     * @param roomCoordinates coordonnes dans la carte
     */
    public ICRogueRoom(List<DiscreteCoordinates > connectorsCoordinates , List<Orientation> orientations , String behaviorName , DiscreteCoordinates roomCoordinates){
        this(behaviorName,roomCoordinates);
        this.connectorsCoordinates = connectorsCoordinates;
        connectorList = new ArrayList<>();
        for (int i =0; i < connectorsCoordinates.size(); i++){
            connectorList.add(new Connector(this, orientations.get(i), connectorsCoordinates.get(i), Connector.ConnectorStatus.INVISIBLE,null));
        }
    }

    public void setRoomConnectorDestination(int index, String destination){
        connectorList.get(index).setDestinationName(destination);
    }

    /**
     *
     * @return si le joueur est dans un etat de discussion
     */
    public boolean inDiscussion(){
        return inDiscussion;
    }

    /**
     * met le jeu dans un etat de discussion ou normal
     * @param inDiscussion
     */
    public void setInDiscussion(boolean inDiscussion) {
        this.inDiscussion = inDiscussion;
    }

    public void setRoomConnector(int index, String destination, Connector.ConnectorStatus status){
        setRoomConnectorDestination(index,destination);
        connectorList.get(index).setStatus(status);
    }


    public void lockRoomConnector(int index, int keyID){
        connectorList.get(index).lock(keyID);
    }
    public void update(float deltaTime){
        super.update(deltaTime);
        /*
        Keyboard keyboard= this.getKeyboard();

        if (keyboard.get(Keyboard.O).isPressed()){
            for(Connector elem : connectorList){
                elem.setStatus(Connector.ConnectorStatus.OPEN);
            }
        }
        if (keyboard.get(Keyboard.L).isPressed()){
            connectorList.get(0).lock(1);
        }

        if (keyboard.get(Keyboard.C).isPressed()){
            for(Connector elem : connectorList){
                elem.setStatus(Connector.ConnectorStatus.CLOSED);
            }
        }
        if (keyboard.get(Keyboard.I).isPressed()){
            for(Connector elem : connectorList){
                elem.setStatus(Connector.ConnectorStatus.INVISIBLE);
            }
        }*/
    }

    @Override
    public boolean isOn() {
        return visited;
    }

    @Override
    public float getIntensity() {
        return 1.0f;
    }

    @Override
    public boolean isOff() {
        return !visited;
    }

    /**
     * Cree l'aire en enregistrant tous ses acteurs
     */
    protected void createArea(){
        for (int i = 0; i<connectorList.size(); i++){
            connectorList.get(i).enterArea(this,connectorsCoordinates.get(i));
        }
    }


    @Override
    public final float getCameraScaleFactor() {
        return ICRogue.CAMERA_SCALE_FACTOR;
    }



    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            setBehavior( new ICRogueBehavior(window, behaviorName)); // set la behavior map
            createArea();
            return true;
        }
        return false;
    }

}
