package ch.epfl.cs107.play.game.icrogue.actor.enemies;


import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.projectiles.Arrow;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Turret extends Enemy{

    private final Orientation[] arrowOrientations ;
    private Arrow arrow;
    private final float COOLDOWN = 2.f;
    private float cooldown = COOLDOWN;

    /**
     * default entity constructor +
     *
     * @param arrowOrientation pour definir les orientations des flèches
     */
    public Turret(Area owner, Orientation orientation, DiscreteCoordinates coordinates, Orientation ...arrowOrientation) {
        super(owner, orientation, coordinates,5);
        setSprite(new Sprite("icrogue/static_npc",1.5f,1.5f,this));
        arrowOrientations = arrowOrientation; // attribuer a la fleche son orientation
    }

    @Override
    public void draw(Canvas canvas) {
        getSprite().draw(canvas);
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        cooldown -= deltaTime;
        if(cooldown <=0){ // Lance une flèche quand le cooldown se retrouve à 0
            for(Orientation orientation : arrowOrientations) { // Pour toutes les orientations du tableau d'orientation une flèche se lance
                arrow = new Arrow(getOwnerArea(), orientation, getCurrentMainCellCoordinates(), 5, 10);
                arrow.enterArea(getOwnerArea(), getCurrentMainCellCoordinates());
            }
            cooldown = COOLDOWN;
        }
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
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);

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



}
