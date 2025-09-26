package ch.epfl.cs107.play.game.icrogue.area;

import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.icrogue.ICRogue;
import ch.epfl.cs107.play.game.icrogue.RandomHelper;
import ch.epfl.cs107.play.game.icrogue.actor.Connector;

import ch.epfl.cs107.play.game.icrogue.area.level0.rooms.Level0Boss;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class Level implements Logic {
    protected ICRogueRoom[][] levelMap;

    private DiscreteCoordinates bossCoor;
    private String firstRoom;
    private int roomNumber = 5;
    private int mapHeight;
    private int mapWidth;

    @Override
    public boolean isOn() {
        return levelMap[bossCoor.x][bossCoor.y].isOn(); // Room is solved when the boss room is solved
    }

    @Override
    public boolean isOff() {
        return levelMap[bossCoor.x][bossCoor.y].isOff();
    }

    @Override
    public float getIntensity() {
        return 1.0f;
    }

    /**
     *
     * @param bossCoor les coordonnes de la piece du boss dans la carte
     */
    protected void setBossCoor(DiscreteCoordinates bossCoor){
        this.bossCoor = bossCoor;
    }

    /** Cree un nouveau niveau a son plus haut niveau d'abstraction
     *
     * @param randomMap si on genere un niveau aleatoire ou pas
     * @param roomsDistribution distribution des types de pieces
     * @param width largeur de la carte // si le niveau n'est pas aléatoire
     * @param height hauteur de la carte
     */
    public Level(boolean randomMap , int[] roomsDistribution , int width , int height){
        bossCoor = new DiscreteCoordinates(0,0);
        this.mapHeight = height;
        this.mapWidth = width;
        if(!randomMap) {
            levelMap = new ICRogueRoom[mapHeight][mapWidth];
            generateFixedMap();
        }else{
            roomNumber = Arrays.stream(roomsDistribution).sum(); // le nombre de pieces a creer est la somme des distributions
            mapWidth = roomNumber;
            mapHeight = roomNumber;
            levelMap = new ICRogueRoom[roomNumber][roomNumber];
            generateRooms(generateRandomRoomPlacement(roomNumber),roomsDistribution); // genere une carte aleatoire
        }
    }

    /**
     * Genere une carte predeterminee
     */
    protected abstract void generateFixedMap();

    /**
     * utile pour creer le joueur dans le jeu ICROGUE
     * @return la piece d'arrivee du joueur dans le level
     */
    public String getFirstRoom() {
        return firstRoom;
    }

    /** Enregistre les aires de la map dans le jeu
     *
     * @param game Le jeu dans lequel les aire sont enregistrés
     */
    public void addAreas(ICRogue game){
        for(int i = 0;i<mapHeight;i++){
            for(int j=0; j<mapWidth;j++){
                if(levelMap[i][j] != null) {
                    game.addArea(levelMap[i][j]);
                }
            }
        }
    }
    public enum MapState {
        NULL , // Empty space
        PLACED , // The room has been placed but not yet explored by the room placement algorithm
        EXPLORED , // The room has been placed andexplored by the algorithm
        BOSS_ROOM , // The room is a boss room
        CREATED; // The room has been instantiated inthe room map
        @Override
        public String toString() {
            return Integer.toString(ordinal());
        }

        }

    /**
     * Genere des pieces specifiques a chaque niveau
     * @param roomPlacement places dans la carte qui doivent etre remplis
     * @param roomDistribution distribution des types de pieces specifiques a placer
     */
    protected void generateRooms(MapState[][] roomPlacement, int[] roomDistribution) {
        List<DiscreteCoordinates> exploredOrPlaced = new ArrayList<>(); // Liste des pieces explores ou places dans la carte des placements
        for(int i = 0 ; i< roomPlacement.length ; i++){
            for(int j = 0; j< roomPlacement[i].length; j++){
                DiscreteCoordinates roomCoords = new DiscreteCoordinates(i,j); // Coordonnees de la piece qu'on est en train de tester
                if(roomPlacement[i][j] == MapState.PLACED || roomPlacement[i][j] == MapState.EXPLORED){
                    exploredOrPlaced.add(roomCoords);
                }
                if(roomPlacement[i][j] == MapState.BOSS_ROOM){
                    setRoom(roomCoords, new Level0Boss(roomCoords)); // si la piece est une boss room, creons la
                    setBossCoor(roomCoords);
                    setUpConnector(roomPlacement,levelMap[roomCoords.x][roomCoords.y]);
                }
            }
        }
        for(int i = 0; i < roomDistribution.length; i++){
            for(int j = 0; j< roomDistribution[i]; j++){
                int randomIndex; // indice random dans la liste des pieces explorees ou placees
                if(exploredOrPlaced.size()!=1) {
                    randomIndex= RandomHelper.roomGenerator.nextInt(0, exploredOrPlaced.size());
                }else{
                    randomIndex =0;
                }
                DiscreteCoordinates coords = exploredOrPlaced.get(randomIndex);
                placeRoom(i,coords); // place une room dans les coordonnes données (i = type dans la room distribution)
                setUpConnector(roomPlacement,levelMap[coords.x][coords.y]); // connecte la piece
                exploredOrPlaced.remove(randomIndex);
            }
        }
    }

    /**
     *  Cree une piece suivant la distribution des pieces dans la carte
     * @param i index dans la distribution des pieces specifiques au niveau
     * @param coords coordonnees de la piece dans la carte
     */
    protected abstract void placeRoom(int i , DiscreteCoordinates coords);


    /**
     * Creates a random room placement using a seed
     * @param roomNumber The numbers of rooms created
     * @return Random room placement
     */
    protected MapState[][] generateRandomRoomPlacement(int roomNumber){
        MapState[][] randomMap =  new MapState[roomNumber][roomNumber];
        for(int i = 0; i< roomNumber; i++){
            for(int j = 0; j< roomNumber;j++){
                randomMap[i][j] = MapState.NULL; //initialise la carete a null
            }
        }
        DiscreteCoordinates center  = new DiscreteCoordinates(roomNumber/2,roomNumber/2);
        randomMap[center.x][center.y] = MapState.PLACED; // place la room au centre
        int roomsToPlace = roomNumber -1; // nombre de pieces a placer (le nombre de pieces initial - 1 car on a déjà placé la salle au centre )
        List<DiscreteCoordinates> placedRooms = new ArrayList<>(); // liste dynamique des pieces placees
        placedRooms.add(center);  // on place celle du centre
        DiscreteCoordinates roomCoords; // coordonnes de la piece a centrer
        int placing ; // entier, nombre de rooms a placer dans les voisins de la piece
        List<Integer> freeNeighbors = new ArrayList<>(); // ordinaux des pieces libres autour de la piece teste
        List<Integer> randomNeighbors = new ArrayList<>(); // des voisins random de la piece

        while(roomsToPlace > 0 ){
            randomNeighbors.clear();
            freeNeighbors.clear();
            int randomPlaced = RandomHelper.roomGenerator.nextInt(placedRooms.size());
            roomCoords = placedRooms.get(randomPlaced);
            for(Orientation orientation : Orientation.values()){
                DiscreteCoordinates toPlace = roomCoords.jump(orientation.toVector()); // coordonnes du voisins a tester
                if((toPlace.x <(roomNumber) && toPlace.y <(roomNumber) && toPlace.x >=0 && toPlace.y >=0) && randomMap[toPlace.x][toPlace.y] == MapState.NULL){
                    freeNeighbors.add(orientation.ordinal());
                }
            }
            int randomRandomizer = Math.min(freeNeighbors.size(), roomsToPlace); // nombre maximal de pieces a placer autour

            if(randomRandomizer > 1) {
                placing = RandomHelper.roomGenerator.nextInt(1,randomRandomizer );
            }else{
                placing = 1;
            }
            if(freeNeighbors.size() != 0) {
                randomNeighbors = RandomHelper.chooseKInList(placing, freeNeighbors);
            }
            for(int j : randomNeighbors){
                DiscreteCoordinates destination =  roomCoords.jump(Orientation.values()[j].toVector());
                     randomMap[destination.x][destination.y] = MapState.PLACED; // on met la room en placed
                     placedRooms.add(destination);
                     roomsToPlace--;
                }

            randomMap[roomCoords.x][roomCoords.y] = MapState.EXPLORED; // la room a ete teste, mettons la en EXPLORED
            placedRooms.remove(randomPlaced); // on l'enleve de la liste des placedrooms
        }
        randomNeighbors.clear();
        freeNeighbors.clear();
        // Ici on utilise le meme fonctionnement mais pour choisir qu'un seul voisin, qui sera la bossRoom
        DiscreteCoordinates destination = new DiscreteCoordinates(0,0);
        roomCoords = placedRooms.get(RandomHelper.roomGenerator.nextInt(0, placedRooms.size()));
        for (Orientation orientation : Orientation.values()){
                DiscreteCoordinates toPlace = roomCoords.jump(orientation.toVector());
                if ((toPlace.x < roomNumber && toPlace.y < roomNumber && toPlace.x >= 0 && toPlace.y >= 0) && randomMap[toPlace.x][toPlace.y] == MapState.NULL) {
                    freeNeighbors.add(orientation.ordinal());
                }
            }
            if (freeNeighbors.size() > 1) {
                destination = roomCoords.jump(Orientation.values()[RandomHelper.chooseKInList(1, freeNeighbors).get(0)].toVector());
            } else if(freeNeighbors.size() == 1){
                destination = roomCoords.jump(Orientation.values()[freeNeighbors.get(0)].toVector());
            }

        randomMap[destination.x][destination.y] = MapState.BOSS_ROOM;
        return randomMap;
    }
/*
    private void printMap(MapState [][] map) {
        System.out.println("Generated map:");
        System.out.print(" | ");
        for (int j = 0; j < map[0]. length; j++) {
            System.out.print(j + " ");
        }
        System.out.println();
        System.out.print("--|-");
        for (int j = 0; j < map[0]. length; j++) {
            System.out.print("--");
        }
        System.out.println();
        for (int i = 0; i < map.length; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[j][i] + " ");
            }
            System.out.println();
        }
        System.out.println();

    }
*/

    /**
     * Regle les connecteurs d'une piece donnee suivant les pieces adjacentes
     * @param roomsPlacement placement des pieces dans la carte pour connaitre les voisins existants
     * @param room piece dont il faut regler les connecteurs
     */
    protected abstract void setUpConnector(MapState [][] roomsPlacement , ICRogueRoom room);

    /**
     * place une piece dans la carte
     * @param coords coordonnees dans la carte
     * @param room piece a placer
     */
    protected void setRoom(DiscreteCoordinates coords, ICRogueRoom room){
        levelMap[coords.x][coords.y] = room;
    }

    /**
     * sets l'aire de destination d'un connecteur spécifique de la piece
     */
    protected void setRoomConnectorDestination(DiscreteCoordinates coords, String destination, ConnectorInRoom connector){
        levelMap[coords.x][coords.y].setRoomConnectorDestination(connector.getIndex(), destination);

    }

    /**
     * sets l'aire de destination d'un connecteur specifique de la piece en l'initialisant comme ferme
     * @param coords coordonnes de la piece
     * @param destination aire de destination
     * @param connector connnecteur specifique a regler
     */
    protected void setRoomConnector(DiscreteCoordinates coords, String destination, ConnectorInRoom connector){
        levelMap[coords.x][coords.y].setRoomConnector(connector.getIndex(),destination, Connector.ConnectorStatus.CLOSED);
    }

    /**
     * ferme le connecteur d'un connecteur specifique d'une piece avec un identifiant de clé precis
     * @param coords
     * @param connector
     * @param keyId
     */
    protected void lockRoomConnector(DiscreteCoordinates coords, ConnectorInRoom connector, int keyId){
         levelMap[coords.x][coords.y].lockRoomConnector(connector.getIndex(), keyId);
    }

    /**
     * initialise la piece d'arrivee du joueur dans la carte
     * @param coords
     */
    protected void setFirstRoomTitle(DiscreteCoordinates coords){
        firstRoom = levelMap[coords.x][coords.y].getTitle();
    }
}
