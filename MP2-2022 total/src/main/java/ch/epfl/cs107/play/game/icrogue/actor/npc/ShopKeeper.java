package ch.epfl.cs107.play.game.icrogue.actor.npc;

import ch.epfl.cs107.play.game.actor.TextGraphics;
import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.HasCoins;
import ch.epfl.cs107.play.game.icrogue.actor.ICRogueActor;
import ch.epfl.cs107.play.game.icrogue.actor.ICRoguePlayer;
import ch.epfl.cs107.play.game.icrogue.actor.projectiles.Arrow;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.awt.*;

import static ch.epfl.cs107.play.game.areagame.actor.Sprite.extractSprites;

public class ShopKeeper extends ICRogueActor {

    private Sprite dialogue;
    private TextGraphics item1;
    private TextGraphics item2;
    private TextGraphics item3;
    private final TextGraphics bindItem1 = new TextGraphics("Use left arrow to buy the air ball", 0.5f, Color.BLACK);
    private final TextGraphics bindItem2 = new TextGraphics("Use right arrow to buy the arrow", 0.5f, Color.BLACK);
    private final TextGraphics bindItem3 = new TextGraphics("Use down arrow to buy the max skin", 0.5f, Color.BLACK);



    private void createAllGraphics(){
        // setup du premier item
        item1 = new TextGraphics("C$:14",0.5f, Color.RED);
        item1.setParent(dialogue);
        item1.setAnchor(new Vector(-5.1f,-3.8f));
        // setup du deuxieme item
        item2 = new TextGraphics("C$:5",0.5f, Color.RED);
        item2.setParent(dialogue);
        item2.setAnchor(new Vector(-1.8f,-3.7f));
        // setup du troisieme item
        item3 = new TextGraphics("C$:11",0.5f, Color.RED);
        item3.setParent(dialogue);
        item3.setAnchor(new Vector(-3.45f,-4.65f));
        // setup des informations additionnelles
        bindItem1.setParent(dialogue);
        bindItem2.setParent(dialogue);
        bindItem3.setParent(dialogue);
        bindItem1.setAnchor(new Vector(-5.7f,-5.15f));
        bindItem2.setAnchor(new Vector(-5.7f,-5.55f));
        bindItem3.setAnchor(new Vector(-5.7f,-5.95f));
    }






    private Sprite [] sprites = extractSprites("assistant.fixed", 4, 1.2f, 1.2f, this, 16, 32); // Ensemble des orientations du sprite
    @Override
    public void update(float dt) {
        Keyboard keyboard = getOwnerArea().getKeyboard();
        super.update(dt);
        switch (getOrientation()) { // sprite en fonction de la position du player
            case UP -> setSprite(sprites[2]);
            case RIGHT -> setSprite(sprites[3]);
            case DOWN -> setSprite(sprites[0]);
            case LEFT -> setSprite(sprites[1]);
        }
        // Change la couleur du prix si on peut/ ne peut pas acheter, ou si deja achete
        if (((ICRogueRoom)getOwnerArea()).getSkinBought()){item3.setFillColor(Color.GREEN);}
        else if (((ICRogueRoom)getOwnerArea()).getGeneralMoney() >= 11){item3.setFillColor(Color.BLUE);}
        else {item3.setFillColor(Color.RED);}

        if (((ICRogueRoom)getOwnerArea()).getAirBallBought()){item1.setFillColor(Color.GREEN);}
        else if (((ICRogueRoom)getOwnerArea()).getGeneralMoney() >= 14){item1.setFillColor(Color.BLUE);}
        else {item1.setFillColor(Color.RED);}

        if (((ICRogueRoom)getOwnerArea()).getArrowBought()){item2.setFillColor(Color.GREEN);}
        else if (((ICRogueRoom)getOwnerArea()).getGeneralMoney() >= 5){item2.setFillColor(Color.BLUE);}
        else {item2.setFillColor(Color.RED);}



        if(keyboard.get(Keyboard.ESCAPE).isPressed()){
            ((ICRogueRoom) getOwnerArea()).setInDiscussion(false);
        }


    }

    public ShopKeeper(Area owner, Orientation orientation, DiscreteCoordinates coordinates) {
        super(owner, orientation, new DiscreteCoordinates(coordinates.x+3, coordinates.y+3 ));
        setSprite(sprites[0]); // initialisation du sprite
        dialogue = new Sprite("zelda/dialog",6,6,this);
        dialogue.setAnchor(new Vector(-6,-7) );
        createAllGraphics();

    }

    public void discuss(){ // pour lancer le dialogue
        ((ICRogueRoom)getOwnerArea()).setInDiscussion(true);
    }
    public void switchOrientation(Orientation orientation){
        orientate(orientation);
    }


    @Override
    public boolean takeCellSpace() {
        return true;
    }

    @Override
    public boolean isCellInteractable() {
        return false;
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICRogueInteractionHandler) v).interactWith(this , isCellInteraction);

    }



    @Override
    public void draw(Canvas canvas) {
        getSprite().draw(canvas); // draw le png
        if (((ICRogueRoom)getOwnerArea()).inDiscussion()){ // draw le dialogue et la boite de dialogue en cas de discussion
            dialogue.draw(canvas);
            item1.draw(canvas);
            item2.draw(canvas);
            item3.draw(canvas);
            bindItem1.draw(canvas);
            bindItem2.draw(canvas);
            bindItem3.draw(canvas);
        }

        }



    }




