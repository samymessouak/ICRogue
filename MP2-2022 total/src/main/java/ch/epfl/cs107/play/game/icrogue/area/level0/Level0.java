package ch.epfl.cs107.play.game.icrogue.area.level0;

import ch.epfl.cs107.play.game.icrogue.area.ConnectorInRoom;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.area.Level;
import ch.epfl.cs107.play.game.icrogue.area.level0.rooms.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;


public class Level0 extends Level {
    private DiscreteCoordinates FIRST_ROOM;

    /**
     * Cree un niveau 0
     */
    public Level0() {
        super(true, RoomType.getRoomDistribution(),5, 5);
        setFirstRoomTitle(FIRST_ROOM);
    }

    private final int PART_1_KEY_ID = 1;
    private final int BOSS_KEY_ID = 2;
    public enum RoomType {
        TURRET_ROOM(2), // type and number of room
        STAFF_ROOM(1),
        BOSS_KEY(1),
        SPAWN(1),
        HEART(1),
        FIONA(1),
        NORMAL(1),
        SHOP(1);
        private final int roomNumber;
        RoomType(int roomNumber){
            this.roomNumber = roomNumber;
        }

        /**
         *
         * @return a list consisting of the distribution of the rooms to construct
         */
        public static int[] getRoomDistribution(){
            int[] roomDistribution = new int[RoomType.values().length];
            for(RoomType roomType : RoomType.values()){
                roomDistribution[roomType.ordinal()] = roomType.roomNumber;
            }
            return roomDistribution;
        }
//..
    }



    protected void generateFixedMap(){
        generateMap2();
    }


    /**
     *  C
     * @param index index dans la distribution des pieces specifiques au niveau
     * @param coords coordonnees de la piece dans la carte
     */
    protected void placeRoom(int index,DiscreteCoordinates coords){
        switch (index) {
            case 0 -> setRoom(coords, new Level0TurretRoom(coords)); // nouvelle turret room
            case 1 -> setRoom(coords, new Level0StaffRoom(coords));
            case 2 -> setRoom(coords, new Level0KeyRoom(coords, BOSS_KEY_ID));
            case 3 -> {
                setRoom(coords, new Level0Room(coords)); // Room normale qui sera la spawn room
                FIRST_ROOM = coords;
                setFirstRoomTitle(coords);
            }
            case 4 -> setRoom(coords, new Level0HeartRoom(coords));
            case 5 -> setRoom(coords, new Level0Room(coords));
            case 6 -> setRoom(coords, new Level0Fiona(coords));
            case 7 -> setRoom(coords, new Level0ShopKeeper(coords));
        }
    }
    /**
     *
     * @param roomsPlacement Carte de placement des rooms necessite pour verifier si la piece possede des voisins NULL
     * @param room Piece qu'on va connecter a ses voisins
     */
    @Override
    protected void setUpConnector(MapState[][] roomsPlacement, ICRogueRoom room) {
        DiscreteCoordinates roomCoords = room.getCoordinates();

        for(ConnectorInRoom connectorCardinality : Level0Room.Level0Connectors.values()){
            DiscreteCoordinates destination = roomCoords.jump(connectorCardinality.getOrientation().toVector());

            // Check if the destination coordinates are within the bounds of the roomsPlacement array
            if( destination.x >= 0 && destination.x < roomsPlacement.length && destination.y >= 0 && destination.y < roomsPlacement.length) {
                MapState state = roomsPlacement[destination.x][destination.y];
                String roomName = "icrogue/level0" + destination.x + destination.y;

                // Set the connector if the destination room has been explored or placed
                if (state == MapState.EXPLORED || state == MapState.PLACED) {
                    setRoomConnector(roomCoords, roomName, connectorCardinality);
                }

                // Lock and set the connector if the destination room is the boss room
                if (state == MapState.BOSS_ROOM) {
                    lockRoomConnector(roomCoords, connectorCardinality, BOSS_KEY_ID);
                    setRoomConnectorDestination(roomCoords, roomName, connectorCardinality);
                }
            }
        }
    }







    private void generateMap1() {
        DiscreteCoordinates room00 = new DiscreteCoordinates(0, 0);
        setRoom(room00, new Level0KeyRoom(room00, PART_1_KEY_ID));
        setRoomConnector(room00, "icrogue/level010", Level0Room.Level0Connectors.E);
        lockRoomConnector(room00, Level0Room.Level0Connectors.E,  PART_1_KEY_ID);
        DiscreteCoordinates room10 = new DiscreteCoordinates(1, 0);
        setRoom(room10, new Level0Room(room10));
        setRoomConnector(room10, "icrogue/level000", Level0Room.Level0Connectors.W);
        FIRST_ROOM = new DiscreteCoordinates(0,0);
    }

    private void generateMap2() {
        DiscreteCoordinates room00 = new DiscreteCoordinates(0, 0);
        setRoom(room00, new Level0TurretRoom(room00));
        setRoomConnector(room00, "icrogue/level010", Level0Room.Level0Connectors.E);

        DiscreteCoordinates room10 = new DiscreteCoordinates(1,0);
        setRoom(room10, new Level0Room(room10));
        setRoomConnector(room10, "icrogue/level011", Level0Room.Level0Connectors.S);
        setRoomConnector(room10, "icrogue/level020", Level0Room.Level0Connectors.E);

        lockRoomConnector(room10, Level0Room.Level0Connectors.W,  BOSS_KEY_ID);
        setRoomConnectorDestination(room10, "icrogue/level000", Level0Room.Level0Connectors.W);

        DiscreteCoordinates room20 = new DiscreteCoordinates(2,0);
        setRoom(room20,  new Level0StaffRoom(room20));
        setRoomConnector(room20, "icrogue/level010", Level0Room.Level0Connectors.W);
        setRoomConnector(room20, "icrogue/level030", Level0Room.Level0Connectors.E);

        DiscreteCoordinates room30 = new DiscreteCoordinates(3,0);
        setRoom(room30, new Level0KeyRoom(room30, BOSS_KEY_ID));
        setRoomConnector(room30, "icrogue/level020", Level0Room.Level0Connectors.W);

        DiscreteCoordinates room11 = new DiscreteCoordinates(1, 1);
        setRoom (room11, new Level0Room(room11));
        setRoomConnector(room11, "icrogue/level010", Level0Room.Level0Connectors.N);
        FIRST_ROOM = new DiscreteCoordinates(1,1);

    }
}
