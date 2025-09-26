package ch.epfl.cs107.play.game.icrogue.actor.items;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.Item;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public class Key extends Item {

    int identifier;

    /**
     *
     * @param identifier identifiant de la cle qui l'associe au connecteur qu'elle ouvre
     */
    public Key(Area area, Orientation orientation, DiscreteCoordinates position, int identifier) {
        super(area, orientation, position, "icrogue/key",0.6f);
        this.identifier = identifier;
    }

    /**
     *
     * @return l'identifiant de la cle qui l'associe au connecteur
     */
    public int getIdentifier() {
        return identifier;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);

    }
}

