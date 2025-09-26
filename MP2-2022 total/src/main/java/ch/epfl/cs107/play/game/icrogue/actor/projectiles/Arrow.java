package ch.epfl.cs107.play.game.icrogue.actor.projectiles;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Interactable;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.ICRogueBehavior;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;



public class Arrow extends Projectile{

    private final ArrowInteractionHandler handler = new ArrowInteractionHandler();

    /**
     *
     *
     * @param damages entier, degats de la fleche
     * @param frames vitesse de deplacement
     */
    public Arrow(Area area, Orientation orientation, DiscreteCoordinates coordinates, int damages, int frames){
        super(area,orientation,coordinates,damages,frames);
        setSprite(new Sprite("zelda/arrow", 1f, 1f, this ,
                new RegionOfInterest (32* orientation.ordinal(), 0, 32, 32),
                new Vector(0, 0)));

    }

    public void update(float deltaTime){
        super.update(deltaTime);
        if(isConsumed()){
            getOwnerArea().unregisterActor(this); //supprime la fleche lorsqu'elle est consume
        }
        else {
            move(getFrames()); //avance constamment jusqu'a etre consume
        }
    }


    @Override
    public boolean isCellInteractable() {
        return super.isCellInteractable();
    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }



    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler , isCellInteraction);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);
    }


    private class ArrowInteractionHandler implements ICRogueInteractionHandler {
        @Override
        public void interactWith(ICRogueBehavior.ICRogueCell cell, boolean isCellInteraction) {
            if(cell.getType().equals(ICRogueBehavior.ICRogueCellType.WALL) || cell.getType().equals(ICRogueBehavior.ICRogueCellType.HOLE)) {
                consume();
            }
        }



    }
}
