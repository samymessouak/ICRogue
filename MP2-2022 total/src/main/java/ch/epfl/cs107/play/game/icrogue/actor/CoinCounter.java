package ch.epfl.cs107.play.game.icrogue.actor;

import ch.epfl.cs107.play.game.actor.Entity;
import ch.epfl.cs107.play.game.actor.TextGraphics;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.io.XMLTexts;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.awt.*;

public class CoinCounter extends Entity {

    private final HasCoins owner;



    private final Sprite cadre;
    private final TextGraphics compteur; // dialogues


    /**
     * Default Entity constructor
     *
     * @param position (Coordinate): Initial position of the entity. Not null
     */
    public CoinCounter(Vector position, HasCoins hasCoins, float width, float height) {
        super(position);
        this.owner = hasCoins;


        cadre = new Sprite("zelda/coinsDisplay",width,height,this);
        compteur = new TextGraphics("0",0.75f, Color.BLACK); // intialisation du texte
        compteur.setParent(cadre);
        compteur.setAnchor(new Vector(1.1f,0.34f));



    }


    @Override
    public void setCurrentPosition(Vector v) {
        super.setCurrentPosition(v);
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        compteur.setText(Integer.toString(owner.getCoins()));

    }

    @Override
    public void draw(Canvas canvas) {
        cadre.draw(canvas);
        compteur.draw(canvas);
    }
}

