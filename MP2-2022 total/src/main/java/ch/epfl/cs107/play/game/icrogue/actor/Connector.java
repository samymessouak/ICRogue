package ch.epfl.cs107.play.game.icrogue.actor;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.*;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.area.level0.rooms.Level0Room;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

public class Connector extends ICRogueActor implements Interactor {
    private String area;
    private ConnectorStatus status;
    private DiscreteCoordinates coordinates;
    private  Orientation orientation;

    public static int NO_KEY_ID = 10;
    private int keyId;

    private String destinationName;
    private DiscreteCoordinates destination;

    /**
     * Pour initialiser nos connectors, avec leur aires  leur sprite, leur orientation et leur statut (voir ENUM)
     * @param area
     * @param orientation default entity constructor
     * @param coordinates
     * @param status etat du connecteur qui determine si on peut le traverser ou pas
     * @param destinationName l'aire de destination du connecteur
     */
    public Connector(Area area,Orientation orientation, DiscreteCoordinates coordinates, ConnectorStatus status, String destinationName){
        super(area, orientation, coordinates);
        status = ConnectorStatus.INVISIBLE;
        this.area = area.getTitle();
        this.coordinates = coordinates;
        this.orientation = orientation.opposite();
        this.status = status;
        this.destinationName = destinationName;
        destination = Level0Room.Level0Connectors.values()[orientation.ordinal()].getDestination();
        setSprite(new Sprite("icrogue/invisibleDoor_"+orientation.ordinal(), (orientation.ordinal()+1)%2+1, orientation.ordinal()%2+1, this));
        keyId = NO_KEY_ID;
    }

    public void setStatus(ConnectorStatus status){
        this.status = status;
    }

    /**
     * verouille la porte et lui associe l'id d'une cle
     * @param keyId identifiant de la cle servant a ouvrir le connecteur ferme
     */
    public void lock(int keyId){
        this.status = ConnectorStatus.LOCKED;
        this.keyId = keyId;

    }

    /**
     * donne une aire de destination a un connecteur
     * @param destinationName String, nom de l'aire de stination
     */
    public void setDestinationName(String destinationName) {
        this.destinationName = destinationName;
    }

    /**
     * changer le sprite du connector en fonction de son etat
     * @param canvas target, not null
     */
    public void draw(Canvas canvas){
        switch(status){

            case INVISIBLE -> setSprite(new Sprite("icrogue/invisibleDoor_"+orientation.ordinal(), (orientation.ordinal()+1)%2+1, orientation.ordinal()%2+1, this));
            case CLOSED -> setSprite(new Sprite("icrogue/door_"+orientation.ordinal(), (orientation.ordinal()+1)%2+1, orientation.ordinal()%2+1, this));
            case LOCKED -> setSprite(new Sprite("icrogue/lockedDoor_"+orientation.ordinal(), (orientation.ordinal()+1)%2+1, orientation.ordinal()%2+1, this));
        }
        if(!status.equals(ConnectorStatus.OPEN)) {
            getSprite().draw(canvas);
        }
     }




    @Override
    public boolean takeCellSpace() {
        boolean solid = false;
        switch(status){ // Le connecteur ne prend l'espace dans l'aire que s'il n'est pas en mode OPEN
            case OPEN -> solid = false;
            case CLOSED, INVISIBLE, LOCKED -> solid = true;
        }
        return solid;
    }



    public enum ConnectorStatus {
        OPEN,
        CLOSED,
        LOCKED,
        INVISIBLE
    }


    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        DiscreteCoordinates coord = getCurrentMainCellCoordinates();
        return List.of(coord , coord.jump(new Vector((getOrientation().ordinal()+1)%2, getOrientation().ordinal()%2)));
    }

    /**
     *
     * @return stat du connecteur (OPEN, INVISIBLE, CLOSED, LOCKED)
     */
    public ConnectorStatus getStatus() {
        return status;
    }

    /**
     *
     * @return identifiant de la cle qui ouvre le connecteur
     */
    public int getKeyId() {
        return keyId;
    }

    /**
     *
     * @return nom de l'aire de destination du connecteur
     */

    public String getDestinationName() {
        return destinationName;
    }

    /**
     *
     * @return coordonnés discrètes, coordonnés d'arrivee du joueur dans l'aire de destination
     */
    public DiscreteCoordinates getDestination() {
        return destination;
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return null;
    }

    @Override
    public boolean wantsCellInteraction() {
        return false;
    }

    @Override
    public boolean wantsViewInteraction() {
        return false;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {

    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        if(((ICRogueRoom)getOwnerArea()).isOn() && this.status.equals(ConnectorStatus.CLOSED)){
            setStatus(ConnectorStatus.OPEN); // Si la room est résolu, il faut ouvrir tous ses connecteurs
        }
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);

    }
}
