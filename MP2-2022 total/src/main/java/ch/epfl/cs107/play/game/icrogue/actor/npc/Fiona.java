package ch.epfl.cs107.play.game.icrogue.actor.npc;

import ch.epfl.cs107.play.game.actor.TextGraphics;
import ch.epfl.cs107.play.game.areagame.Area;
import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.actor.ICRogueActor;
import ch.epfl.cs107.play.game.icrogue.actor.ICRoguePlayer;
import ch.epfl.cs107.play.game.icrogue.actor.items.Gift;
import ch.epfl.cs107.play.game.icrogue.area.ICRogueRoom;
import ch.epfl.cs107.play.game.icrogue.handler.ICRogueInteractionHandler;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.io.XMLTexts;
import ch.epfl.cs107.play.window.Keyboard;

import java.awt.*;

import static ch.epfl.cs107.play.game.areagame.actor.Sprite.extractSprites;

public class Fiona extends ICRogueActor {
    private final String[] enchainementDialogue = {"1","2","3","4","5","6","7","8"}; // Ensemble des keys necessaires au dialogue
    private Sprite [] sprites = extractSprites("assistant.fixed", 4, 1.2f, 1.2f, this, 16, 32); // Ensemble des orientations du sprite
    private Gift gift;

    private boolean secondDialog = false; //

    private boolean playerHasStaff = false; // pour determiner si le player a le staff

    private int i; // compteur pour savoir quelle key utiliser dans le dialogue

    public void discuss(boolean hasStaff){ // pour lancer le dialogue

        if(hasStaff){
            playerHasStaff = true;
        }

        ((ICRogueRoom)getOwnerArea()).setInDiscussion(true);

    }

    public void update(float dt) { // pour gerer quel dialogue utiliser

        Keyboard keyboard= getOwnerArea().getKeyboard();

        super.update(dt);

        switch (getOrientation()){ // sprite en fonction de la position du player
            case UP -> setSprite(sprites[2]);
            case RIGHT -> setSprite(sprites[3]);
            case DOWN -> setSprite(sprites[0]);
            case LEFT -> setSprite(sprites[1]);
        }
        if(playerHasStaff && i==6){ // pour reinitialiser la discussion après avoir dis Non
            i=0;
        }else{
            if(gift.isCollected()) { // cas de discussion si on a deja prit le gift
                dialogue.setText(XMLTexts.getText(enchainementDialogue[7]));
                    if (keyboard.get(Keyboard.UP).isPressed()) {
                        ((ICRogueRoom)getOwnerArea()).setInDiscussion(false);
                    }

             }else {
                if (i == 3) { // condition : si le joueur doit faire le choix de complimenter ou pas le png
                    if (keyboard.get(Keyboard.N).isPressed()) {
                        i = 4; // reponse negative
                        dialogue.setText(XMLTexts.getText(enchainementDialogue[i]));
                    }
                    if (keyboard.get(Keyboard.S).isPressed()) {
                        i = 5; // reponse positive
                        dialogue.setText(XMLTexts.getText(enchainementDialogue[i]));
                        secondDialog = true;
                        getOwnerArea().registerActor(gift);
                    }
                } else {

                    if (keyboard.get(Keyboard.UP).isPressed()) {

                        if ((i == 4 || i == 5 || i == 6)) { // condition : fin de dialogue ( 3 fins possible )
                            i = 0;
                            dialogue.setText(XMLTexts.getText(enchainementDialogue[i]));
                            ((ICRogueRoom) getOwnerArea()).setInDiscussion(false);
                        } else {
                            if (!playerHasStaff) { // determine si le player a un baton
                                i = 6;
                                dialogue.setText(XMLTexts.getText(enchainementDialogue[i]));
                            } else {
                                i++;
                                dialogue.setText(XMLTexts.getText(enchainementDialogue[i]));

                            }
                        }
                    }
                }
        }
        }


    }
    private Sprite boiteDeDialogue; // sprite de la boite de dialogue
    private TextGraphics dialogue; // dialogues

    public Fiona(Area owner, Orientation orientation, DiscreteCoordinates coordinates) {
        super(owner, orientation, coordinates);
        setSprite(sprites[0]); // initialisation du sprite
        boiteDeDialogue = new Sprite("dialog", 10, 2f, this); // initialisation du sprite de la boite de dialogue
        boiteDeDialogue.setAnchor(new Vector(-5,-5f)); // positionnement de la boite de dialogue
        dialogue = new TextGraphics(XMLTexts.getText(enchainementDialogue[0]),0.4f,Color.BLACK); // intialisation du texte
        dialogue.setFontName("fonts/OpenSans-Italic.ttf"); // police d'ecriture
        dialogue.setParent(boiteDeDialogue);
        dialogue.setAnchor(new Vector(-4.7f,-3.6f)); // positionnement du dialogue
        gift = new Gift(owner,orientation,getCurrentMainCellCoordinates().right());
    }

    /**
     * Pour permettre de changer l'orientation du png
     * @param orientation
     */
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
            boiteDeDialogue.draw(canvas);
            dialogue.draw(canvas);
        }
        if(secondDialog) {
            gift.draw(canvas);
        }


    }
}
