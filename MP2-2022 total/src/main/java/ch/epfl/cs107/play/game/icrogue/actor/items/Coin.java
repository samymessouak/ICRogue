package ch.epfl.cs107.play.game.icrogue.actor.items;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Animation;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.Item;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Canvas;

public class Coin extends Item {
    private final Sprite[] sprites = Sprite.extractSprites("zelda/coin",4,1,1,this,16,16);
    private final Animation animation = new Animation(4,sprites);
    public Coin(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
    }

    @Override
    /**
     * default entity constructor
     */
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) { // pour gerer les interactions
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);

    }

    @Override
    public void update(float deltaTime) {
        animation.update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {animation.draw(canvas);
    }
}
