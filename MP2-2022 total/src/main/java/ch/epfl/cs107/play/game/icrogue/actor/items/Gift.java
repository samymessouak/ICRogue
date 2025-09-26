package ch.epfl.cs107.play.game.icrogue.actor.items;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.Item;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public class Gift extends Item {
    /**
     *
     default entity constructor
     */
    public Gift(Area owner, Orientation orientation, DiscreteCoordinates coordinates){ // init le gift
        super(owner, orientation, coordinates, "Inball",1);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) { // pour gerer l'interaction du gift
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);
    }

}
