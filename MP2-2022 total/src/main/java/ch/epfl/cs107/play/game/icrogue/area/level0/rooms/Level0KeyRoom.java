package ch.epfl.cs107.play.game.icrogue.area.level0.rooms;

import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.icrogue.actor.items.Key;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public class Level0KeyRoom extends Level0ItemRoom{
    private final Key key;

    /**
     * Room contenant une cle
     * @param roomCoordinates
     * @param keyId identifiant de la cle dans la piece
     */
    public Level0KeyRoom(DiscreteCoordinates roomCoordinates, int keyId) {
        super(roomCoordinates);
        key = new Key(this, Orientation.DOWN, new DiscreteCoordinates(5,5),keyId);
        addItem(key);
    }


}
