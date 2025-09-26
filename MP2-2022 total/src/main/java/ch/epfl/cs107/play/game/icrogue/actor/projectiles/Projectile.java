package ch.epfl.cs107.play.game.icrogue.actor.projectiles;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Interactor;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.ICRogueActor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public abstract class Projectile extends ICRogueActor implements Consumable, Interactor {
    private final int DEFAULT_DAMAGE = 1; // damage par defaut des projectiles
    private final int DEFAULT_MOVE_DURATION = 20; // move par defaut des projectiles
    private final int frames;
    private final int damages;
    private boolean isConsumed;
    private Sprite sprite;

    public void draw(Canvas canvas){
        sprite.draw(canvas);
    }


    public int getDamages(){
        return damages;
    }
    public int getFrames(){
        return frames;
    }

    /**
     * Pour affecter les valeurs par défauts aux projectiles si les degat et la vitesse de deplacement n'ont pas été precisé
     * @param area
     * @param orientation
     * @param coordinates
     */
    public Projectile(Area area, Orientation orientation, DiscreteCoordinates coordinates){
        super(area, orientation, coordinates);
        frames = DEFAULT_MOVE_DURATION;
        damages = DEFAULT_DAMAGE;
    }

    /**
     *
     * @param damages entier, dégats de la fleche
     * @param frames entier, "vitesse" de la fleche
     */
    public Projectile(Area area, Orientation orientation, DiscreteCoordinates coordinates, int damages, int frames){
        super(area,orientation,coordinates);
        this.damages=damages;
        this.frames=frames;
    }

    /**
     * Met le projectile dans un etat consume
     */
    public void consume(){
        isConsumed = true;
    }

    /**
     *
     * @return si le projectile a ete consume
     */
    public boolean isConsumed(){
        return isConsumed;
    }

    public void setSprite(Sprite sprite){
        this.sprite = sprite;
    }
    @Override
    public boolean takeCellSpace() {
        return true;
    }
    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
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
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }


}
