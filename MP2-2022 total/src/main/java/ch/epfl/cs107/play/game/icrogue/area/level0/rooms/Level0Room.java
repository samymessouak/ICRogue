package ch.epfl.cs107.play.game.icrogue.area.level0.rooms;

import ch.epfl.cs107.play.game.areagame.actor.Background;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.icrogue.area.ConnectorInRoom;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

import java.util.ArrayList;
import java.util.List;

public class Level0Room extends ICRogueRoom {

    public enum Level0Connectors implements ConnectorInRoom {
        // ordre des attributs: position , destination , orientation

        N(new DiscreteCoordinates(4, 9), new DiscreteCoordinates(5, 1), Orientation.UP),

        E(new DiscreteCoordinates(9, 4), new DiscreteCoordinates(1, 5), Orientation.RIGHT),

        S(new DiscreteCoordinates(4, 0), new DiscreteCoordinates(5, 8), Orientation.DOWN),

        W(new DiscreteCoordinates(0, 4), new DiscreteCoordinates(8, 5), Orientation.LEFT);


        private final DiscreteCoordinates connectorPosition;
        private final DiscreteCoordinates connectorDestination;
        private final Orientation orientation;

        Level0Connectors(DiscreteCoordinates connectorPosition, DiscreteCoordinates connectorDestination, Orientation orientation){
            this.connectorPosition = connectorPosition ;
            this.connectorDestination = connectorDestination;
            this.orientation = orientation;
        }

        /**
         * Permet d'obtenir l'ensembles des orientations des connectors dans l'ordre
         * @return la liste des orientations
         */
        private static List <Orientation> getAllConnectorsOrientation(){
            List <Orientation > orientationList = new ArrayList<>();

            for(Level0Connectors ori : Level0Connectors.values()){
                orientationList.add(ori.orientation);
            }
            return orientationList;
        }

        /**
         * Permet d'obtenir l'ensemble des positions des connectors dans l'ordre
         * @return l'ensembles des positions dans une liste
         */
        private static List <DiscreteCoordinates> getAllConnectorsPosition(){
            List<DiscreteCoordinates > positionList = new ArrayList<>();
            for(Level0Connectors pos : Level0Connectors.values()){
                positionList.add(pos.connectorPosition);
            }
            return positionList;
        }

        public Orientation getOrientation() {
            return orientation;
        }

        @Override
        public int getIndex() {
            return this.ordinal();
        }

        @Override
        public DiscreteCoordinates getDestination() {
            return connectorDestination;
        }
    }


    @Override
    public String getTitle() {
        return "icrogue/level0"+getCoordinates().x+getCoordinates().y;
    }



    protected void createArea() {
        super.createArea();
        registerActor(new Background(this, getBehaviorName()));
    }

    /**
     * Room par defaut
     * @param roomCoordinates
     */
    public Level0Room(DiscreteCoordinates roomCoordinates){
        super(Level0Connectors.getAllConnectorsPosition(),Level0Connectors.getAllConnectorsOrientation(),"icrogue/Level0Room", roomCoordinates);
    }
}