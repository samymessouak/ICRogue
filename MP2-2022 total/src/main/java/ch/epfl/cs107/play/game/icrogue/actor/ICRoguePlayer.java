package ch.epfl.cs107.play.game.icrogue.actor;

import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.*;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.enemies.Zombie;
import ch.epfl.cs107.play.game.icrogue.actor.items.*;
import ch.epfl.cs107.play.game.icrogue.actor.npc.Dog;
import ch.epfl.cs107.play.game.icrogue.actor.npc.Fiona;
import ch.epfl.cs107.play.game.icrogue.actor.npc.ShopKeeper;
import ch.epfl.cs107.play.game.icrogue.actor.projectiles.Arrow;
import ch.epfl.cs107.play.game.icrogue.actor.projectiles.Fire;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ICRoguePlayer extends ICRogueActor implements Interactor, HasHP, HasCoins{
    private final ICRoguePlayerInteractionHandler handler = new ICRoguePlayerInteractionHandler();
    private int hp;
    private final List<Integer> keys = new ArrayList<>();
    private Connector connection;

    private Dog dog;
    private  boolean hasStaff = false; // determiner si le player possede le baton
    private boolean transition = false;
    private int money = 0;


    private boolean isAlive = true;
    private int damageCooldown = 5; // pour par se prendre des damages indetermine a cause des projectiles
    private int fireSpeed = 7; // pour modifier plus tard la vitesse des boules de feux grace au pnj

    private final Sprite shadow = new Sprite("shadow",1,0.5f,this,new RegionOfInterest(0,0,16,16),new Vector(0,0.1f)); // sprite de l'ombre

    //sprite utilisés lors du lancer des boules de feux
    private Sprite [][] staffSprites = Sprite.extractSprites("zelda/player.staff_water",
            4, 2, 2,
            this , 32, 32, new Orientation[] {Orientation.DOWN ,
                    Orientation.UP , Orientation.RIGHT, Orientation.LEFT});
    // sprite utilisés lors du deplacement
    private Sprite [][] sprites = Sprite.extractSprites("zelda/player",
            4, 1, 2,
            this , 16, 32, new Orientation[] {Orientation.DOWN ,
                    Orientation.RIGHT , Orientation.UP, Orientation.LEFT});

    // crée un tableau de 4 animation

    //animation des sprites
    private Animation[] idleAnimations =
            Animation.createAnimations(MOVE_DURATION/2, sprites);
    private Animation[] animations;
    // animation des sprites du baton
    private Animation[] staffAnimations = Animation.createAnimations(MOVE_DURATION/2, staffSprites);


    /// Animation duration in frame number
    @Override
    public void draw(Canvas canvas){
        shadow.draw(canvas);
        animations[getOrientation().ordinal()].draw(canvas);
    }

    /**
     * Determine si le joueur est en train de changer d'aire
     * @param transition true :  the player is transitioning
     */
    public void setTransition(boolean transition) {
        this.transition = transition;
    }

    /**
     *
     * @return Si le joueur est en transition d'aire
     */
    public boolean isTransition(){
        return transition;
    }

    public static final int MOVE_DURATION = 2;

    private float animationTimer = 0;
    /**
     * Demo actor
     *
     */
    public ICRoguePlayer(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String spriteName) {
        super(owner, orientation, coordinates,spriteName);
        this.hp = 100;
        dog = new Dog(getOwnerArea(),getOrientation(), coordinates);
    }

    public int getHp() {
        return hp;
    }
    public int getCoins(){
        return money;
    }

    @Override
    public void update(float deltaTime) {
        Keyboard keyboard = getOwnerArea().getKeyboard();

        super.update(deltaTime);
        animationTimer -= deltaTime;
        if(!((ICRogueRoom)getOwnerArea()).inDiscussion()) {
            Fire bouleDeFeu;
            if(animationTimer<=0) { // Si le timer atteint  0, l'animation sera celle par défaut
                animations = idleAnimations;
                shadow.setAnchor(new Vector(0,0.1f));
            }

            moveIfPressed(Orientation.LEFT, keyboard.get(Keyboard.LEFT));
            moveIfPressed(Orientation.UP, keyboard.get(Keyboard.UP));
            moveIfPressed(Orientation.RIGHT, keyboard.get(Keyboard.RIGHT));
            moveIfPressed(Orientation.DOWN, keyboard.get(Keyboard.DOWN));

            if (keyboard.get(Keyboard.X).isPressed() && hasStaff) {
                animations = staffAnimations; // si une boule de feu est lancée, l'animation à afficher est celle de staffAnimation
                shadow.setAnchor(new Vector(0.5f,0.1f));
                animationTimer = 0.5f;

                    bouleDeFeu = new Fire(getOwnerArea(), getOrientation(), getCurrentMainCellCoordinates().jump(getOrientation().toVector()), 1, fireSpeed);


                bouleDeFeu.enterArea(getOwnerArea(), getCurrentMainCellCoordinates());
            }


            if (damageCooldown > 0) {
                damageCooldown -= deltaTime;
            }
            if (hp <= 0) {
                die();
            }
            if(isDisplacementOccurs()){
                animations[getOrientation().ordinal()].update(deltaTime);
            }
            staffAnimations[getOrientation().ordinal()].update(deltaTime);


        } else {
            if(((ICRogueRoom)getOwnerArea()).getKeyDiscussion() == 2){
                if(keyboard.get(Keyboard.LEFT).isPressed() && money >= 14 && !((ICRogueRoom)getOwnerArea()).getAirBallBought() ){
                    money -=14;
                    ((ICRogueRoom)getOwnerArea()).setGeneralMoney(money);
                    ((ICRogueRoom)getOwnerArea()).setAirBallBought(true);



                }/// A COMPLETER
                if(keyboard.get(Keyboard.RIGHT).isPressed() && money >= 5 && !((ICRogueRoom)getOwnerArea()).getArrowBought()) {
                    money -= 5;
                    ((ICRogueRoom)getOwnerArea()).setGeneralMoney(money);
                    ((ICRogueRoom)getOwnerArea()).setArrowBought(true);

                }/// A COMPLETER
                if(keyboard.get(Keyboard.DOWN).isPressed() && money >= 11 && !((ICRogueRoom)getOwnerArea()).getSkinBought()){
                    money -= 11;
                    ((ICRogueRoom)getOwnerArea()).setGeneralMoney(money);
                    ((ICRogueRoom)getOwnerArea()).setSkinBought(true);



                }/// A COMPLETER

            }

        }

    }
    /**
     * Orientate and Move this player in the given orientation if the given button is down
     * @param orientation (Orientation): given orientation, not null
     * @param b (Button): button corresponding to the given orientation, not null
     */
    private void moveIfPressed(Orientation orientation, ch.epfl.cs107.play.window.Button b){
        if(b.isDown()) {
            if (!isDisplacementOccurs() && getOrientation().equals(orientation) ) {
                move(MOVE_DURATION);
            }
            orientate(orientation);

        }

    }

    /**
     * Puts the player in an unalive state
     */
    public void die(){
        isAlive = false;
    }

    /**
     *
     * @return is the  player alive
     */
    public boolean isAlive() {
        return isAlive;
    }

    ///Ghost implements Interactable


    /**
     * Lets the player leaves his area to enter another one (or not)
     */
    public void leaveArea(){
        getOwnerArea().unregisterActor(this);
    }


    /**
     *
     * @param area (Area): initial area, not null
     * @param position (DiscreteCoordinates): initial position, not null
     */
    @Override
    public void enterArea(Area area, DiscreteCoordinates position){
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
        dog.enterArea(getOwnerArea(),position);
        area.setVisited(true);
        resetMotion();
    }

    /**
     *
     * @param damages decremente les hps du player
     */
    public void damaged(float damages){
        hp -= damages;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        Keyboard keyboard= getOwnerArea().getKeyboard();
        return keyboard.get(Keyboard.W).isPressed();
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler , isCellInteraction);
    }


    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }

    /**
     *
     * @return le connecteur avec lequel le joueur est en train d'interagir
     */
    public Connector getConnection() {
        return connection;
    }

    /**
     *
     * @param id identifiant de la cle qui est necessite pour ouvrir le connecteur
     * @return si le joueur possede la cle avec le bon id
     */
    private boolean unlock(int id){
        for(int i : keys){
            if(i==id){
                return true;
            }
        }
        return false;
    }

    /**
     *
     * @param id identifiant de la cle a rajouter dans l'ensemble dynamique des cles
     */
    private void addKey(int id){
        keys.add(id);
    }



    private class ICRoguePlayerInteractionHandler implements ICRogueInteractionHandler {


        @Override
        public void interactWith(Staff stick, boolean isCellInteraction) {
            if(!isCellInteraction){
                stick.collect();
                hasStaff = true;
            }
        }

        @Override
        public void interactWith(Key key, boolean isCellInteraction) {
            if(isCellInteraction){
                key.collect();
                addKey(key.getIdentifier());
            }
        }
        @Override
        public void interactWith(Gift gift, boolean isCellInteraction) {
            if(isCellInteraction){
                gift.collect();
                fireSpeed = 2;

            }
        }


        @Override
        public void interactWith(Connector connector, boolean isCellInteraction) {
            if(isCellInteraction){
                if(connector.getStatus().equals(Connector.ConnectorStatus.OPEN) && !isDisplacementOccurs()){
                    transition = true;
                    connection = connector;
                }
            }else{
                if(unlock(connector.getKeyId())){ connector.setStatus(Connector.ConnectorStatus.OPEN);}
            }
        }

        @Override
        public void interactWith(Arrow arrow, boolean isCellInteraction) {
            if(isCellInteraction){
                if(!arrow.isConsumed()) {
                    arrow.consume();
                    damaged(arrow.getDamages());
                    damageCooldown = 5;
                }
            }
        }

        @Override
        public void interactWith(Heart heart, boolean isCellInteraction) {
            if(isCellInteraction){
                heart.collect();
                hp = 100;
            }
        }

        @Override
        public void interactWith(Zombie zombie, boolean isCellInteraction) {
            if(isCellInteraction){
                hp-=2;
            }
        }

        @Override
        public void interactWith(Fiona fiona, boolean isCellInteraction) {
            if(!isCellInteraction){
                fiona.switchOrientation(getOrientation().opposite());
                fiona.discuss(hasStaff);
                ((ICRogueRoom)getOwnerArea()).setKeyDiscussion(1);
            }
        }

        @Override
        public void interactWith(ShopKeeper shopKeeper, boolean isCellInteraction) {
            if(!isCellInteraction){
                shopKeeper.switchOrientation(getOrientation().opposite());
                shopKeeper.discuss();
                ((ICRogueRoom)getOwnerArea()).setGeneralMoney(money);
                ((ICRogueRoom)getOwnerArea()).setKeyDiscussion(2);
            }
        }


        @Override
        public void interactWith(Coin coin, boolean isCellInteraction) {
            if(isCellInteraction){
                coin.collect();
                money += 5;
            }
        }
    }

}
