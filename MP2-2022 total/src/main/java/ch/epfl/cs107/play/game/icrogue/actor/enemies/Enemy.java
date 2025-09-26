package ch.epfl.cs107.play.game.icrogue.actor.enemies;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Interactable;
import ch.epfl.cs107.play.game.areagame.actor.Interactor;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.RandomHelper;
import ch.epfl.cs107.play.game.icrogue.actor.HasHP;
import ch.epfl.cs107.play.game.icrogue.actor.ICRogueActor;
import ch.epfl.cs107.play.game.icrogue.actor.ICRoguePlayer;
import ch.epfl.cs107.play.game.icrogue.actor.items.Coin;
import ch.epfl.cs107.play.game.icrogue.actor.projectiles.Fire;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public abstract class Enemy extends ICRogueActor implements Interactor, HasHP {
    private boolean alive = true; // determiner si l'ennemi est en vie ou pas

    private int hp; // vie des ennemis
    public Enemy(Area owner, Orientation orientation, DiscreteCoordinates coordinates, int hp) {
        super(owner, orientation, coordinates);
        this.hp = hp;
    }

    EnemyInteractionHandler handler = new EnemyInteractionHandler(); // gerer l'interaction des ennemis

    @Override
    public int getHp() {
        return hp;
    }

    public boolean isAlive() {
        return alive;
    }

    /**
     * Tue l'ennemi et l'enlève de l'aire
     */
    public void kill(){
        alive = false;
        this.leaveArea();   }

    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler , isCellInteraction);
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);
    }
    @Override
    public void update(float deltaTime) {
        Coin coins;
        super.update(deltaTime);
        if(hp <= 0){
            kill();
            coins = new Coin(getOwnerArea(), getOrientation(), new DiscreteCoordinates(RandomHelper.roomGenerator.nextInt(1,8),RandomHelper.roomGenerator.nextInt(1,8)));
            getOwnerArea().registerActor(coins);

        }
    }

    private class EnemyInteractionHandler implements ICRogueInteractionHandler {
        @Override
        public void interactWith(ICRoguePlayer player, boolean isCellInteraction) {
            if(isCellInteraction) {
                hp -= 1;
            }
        }

        @Override
        public void interactWith(Fire fireball, boolean isCellInteraction) {
            if(isCellInteraction) {
                hp -= 5;
            }
        }
    }
}
