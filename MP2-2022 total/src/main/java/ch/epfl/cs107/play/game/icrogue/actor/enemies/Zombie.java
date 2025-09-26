package ch.epfl.cs107.play.game.icrogue.actor.enemies;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.AreaGraph;
import ch.epfl.cs107.play.game.areagame.actor.Animation;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.HPBar;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;
import java.util.Queue;

import static ch.epfl.cs107.play.game.icrogue.actor.ICRoguePlayer.MOVE_DURATION;

public class Zombie extends Enemy{
    private final AreaGraph graph = new AreaGraph();

    private final HPBar bar = new HPBar(new Vector(getPosition().x,getPosition().y),this,1,0.2f);

    private Sprite [][] sprites = Sprite.extractSprites("zelda/flameskull",
            4, 3, 3,
            this , 32, 32, new Orientation[] {Orientation.UP ,
                    Orientation.LEFT , Orientation.DOWN, Orientation.RIGHT});
    // crée un tableau de 4 animation

    //animation des sprites
    private Animation[] animations =
            Animation.createAnimations(MOVE_DURATION/2, sprites);


    /**
     *
     * Default entity constructor
     */
    public Zombie(Area owner, Orientation orientation, DiscreteCoordinates coordinates) {
        super(owner, orientation, coordinates,100);
        graph.addAreaNodes(); //Adds the nodes linked to the area
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        Queue<Orientation > path = graph.shortestPath(this.getCurrentMainCellCoordinates() , ((ICRogueRoom)getOwnerArea()).getPlayerPosition());
        if(path != null) {
            Orientation nextOrientation = path.poll();
            orientate(nextOrientation); // Trouve la derniere orientation
            if(getOrientation() == nextOrientation) {
                move(8); //Avance enfonction de la position du joueur
            }
        }

        bar.setCurrentPosition(new Vector(getPosition().x +0.7f,getPosition().y-0.2f)); // Boss HP bar
        bar.update(deltaTime);
        animations[getOrientation().ordinal()].update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        animations[getOrientation().ordinal()].draw(canvas);
        bar.draw(canvas);
    }
    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }
    @Override
    public boolean wantsCellInteraction() {
        return true;
    }
    @Override
    public boolean wantsViewInteraction() {
        return true;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);
    }
}
