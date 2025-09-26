package ch.epfl.cs107.play.game.icrogue.actor.npc;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.AreaGraph;
import ch.epfl.cs107.play.game.areagame.actor.Animation;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.ICRogueActor;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Queue;

import static ch.epfl.cs107.play.game.icrogue.actor.ICRoguePlayer.MOVE_DURATION;

public class Dog extends ICRogueActor {
    private final AreaGraph graph = new AreaGraph();

    private Sprite[][] sprites = Sprite.extractSprites("doberman",
            4, 2, 2,
            this , 48, 96, new Orientation[] {Orientation.DOWN ,
                    Orientation.LEFT , Orientation.RIGHT, Orientation.UP});
    // crée un tableau de 4 animation

    //animation des sprites
    private Animation[] animations =
            Animation.createAnimations(MOVE_DURATION/2, sprites);

    /**
     * Cree un chien qui te suit
     */
    public Dog(Area owner, Orientation orientation, DiscreteCoordinates coordinates) {
        super(owner, orientation, coordinates);
        graph.addAreaNodes(); //Adds the nodes linked to the area

    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        Queue<Orientation > path = null;
        if( ((ICRogueRoom)getOwnerArea()).getPlayerPosition()!= null){
            path = graph.shortestPath(this.getCurrentMainCellCoordinates() , ((ICRogueRoom)getOwnerArea()).getPlayerPosition().jump(Orientation.LEFT.toVector()));
        }
        if(path != null) {
            Orientation nextOrientation = path.poll();
            orientate(nextOrientation); // Trouve la derniere orientation
            if(getOrientation() == nextOrientation) {
                move(4); //Avance en fonction de la position du joueur
            }
        }
        if(isDisplacementOccurs()) {
            animations[getOrientation().ordinal()].update(deltaTime);
        }
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);
    }

    @Override
    public void draw(Canvas canvas) {
        animations[getOrientation().ordinal()].draw(canvas);
    }
}
