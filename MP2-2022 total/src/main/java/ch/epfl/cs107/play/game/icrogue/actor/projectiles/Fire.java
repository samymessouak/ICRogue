package ch.epfl.cs107.play.game.icrogue.actor.projectiles;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Animation;
import ch.epfl.cs107.play.game.areagame.actor.Interactable;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.ICRogueBehavior;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Fire extends Projectile{

    FireBallInteractionHandler handler = new FireBallInteractionHandler(); // pour gerer les interactions de la boule de feu
    int ANIMATION_DURATION = 2;

    Animation animation; // pour animer la boule de feu lors de son lancée




    public Fire(Area area, Orientation orientation, DiscreteCoordinates coordinates, int damages, int frames){
        super(area,orientation,coordinates,damages,frames);
        if(((ICRogueRoom)getOwnerArea()).getAirBallBought()) {
            setSprite(new Sprite("zelda/magicWaterProjectile", 1.f, 1.f, this, new RegionOfInterest(0, 0, 16, 16), new Vector(0, 0)));
            Sprite[] sprites = Sprite.extractSprites("zelda/magicWaterProjectile", 7, 1, 1,
                    this, 32, 32);
            animation = new Animation(2,sprites,true);

        } /*else if (((ICRogueRoom)getOwnerArea()).getArrowBought()) {
            setSprite(new Sprite("zelda/arrow", 1.f, 1.f, this, new RegionOfInterest(0, 0, 16, 16), new Vector(0, 0)));
            Sprite[] sprites = {getSprite(),getSprite(),getSprite(),getSprite()};
            animation = new Animation(ANIMATION_DURATION,sprites,true);

        }*/ else {

                setSprite(new Sprite("zelda/fire", 1.f, 1.f, this, new RegionOfInterest(0, 0, 16, 16), new Vector(0, 0)));
                Sprite[] sprites = Sprite.extractSprites("zelda/fire", 7, 1, 1,
                        this, 16, 16);
                animation = new Animation(ANIMATION_DURATION,sprites,true);

            }
        }





    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }


    public void update(float deltaTime){
        super.update(deltaTime);
        //On determine si la boule de feu se deplace ou si il faut la supprimer de l'aire actuelle, et update son animation
        if(isConsumed()){
            getOwnerArea().unregisterActor(this);
        }
        else {

            move(getFrames());

        }
        if(!getOwnerArea().canEnterAreaCells(this,getNextCurrentCells())){
            consume();
        }

        animation.update(deltaTime);
    }





    @Override
    public boolean takeCellSpace() {
        return false;
    }


    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler , isCellInteraction);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);

    }

    private class FireBallInteractionHandler implements ICRogueInteractionHandler {
        @Override
        public void interactWith(ICRogueBehavior.ICRogueCell cell, boolean isCellInteraction) {
            if(cell.getType().equals(ICRogueBehavior.ICRogueCellType.WALL) || cell.getType().equals(ICRogueBehavior.ICRogueCellType.HOLE)) {
                consume();
            }

        }


    }
}
