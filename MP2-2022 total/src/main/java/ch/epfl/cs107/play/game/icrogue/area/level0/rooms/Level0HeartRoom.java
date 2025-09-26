package ch.epfl.cs107.play.game.icrogue.area.level0.rooms;

import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.icrogue.actor.items.Heart;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public class Level0HeartRoom extends Level0ItemRoom{
    /**
     * Creates a new room containing a heart item
     * @param roomCoordinates
     */
    public Level0HeartRoom(DiscreteCoordinates roomCoordinates) {
        super(roomCoordinates);
        addItem(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(5,5)));
    }

}
