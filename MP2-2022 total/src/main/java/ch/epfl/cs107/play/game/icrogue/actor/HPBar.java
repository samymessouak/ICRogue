package ch.epfl.cs107.play.game.icrogue.actor;

import ch.epfl.cs107.play.game.actor.Entity;
import ch.epfl.cs107.play.game.areagame.actor.Sprite;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

public class HPBar extends Entity {




    private final HasHP owner; // l'acteur qui va etre associe a la barre d'hp

    private final float cadreRatio = 4.0f/3.0f;
    private final float barRatio = 1f/0.8f;
    private final Sprite cadre; // cadre
    private final Sprite bar; // bare d'hp dont la taille va se modifier

    private final float ratio; // ratio entre la largeur de la barre et le niveau d'hp maximal
    /**
     * Default Entity constructor
     *
     * @param position (Coordinate): Initial position of the entity. Not null
     */
    public HPBar(Vector position, HasHP hasHP, float width, float height) {
        super(position);
        this.owner = hasHP;
        cadre = new Sprite("HPBar",cadreRatio * width,height * barRatio,this);
        bar = new Sprite("redBar",width,height,this,new RegionOfInterest(0,0,10,10),new Vector(width * (1f/3.7f),height*(1f/20f)));
        ratio = (width/ owner.getHp());
    }


    @Override
    public void setCurrentPosition(Vector v) {
        super.setCurrentPosition(v); // Utile pour modifier la position de la barre d'hp lorsqu'elle devra suivre l'acteur
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        bar.setWidth(owner.getHp() * ratio); // la barre va changer de largeur en fonction de l'hp actuel de l'acteur
    }

    @Override
    public void draw(Canvas canvas) {
        bar.draw(canvas);
        cadre.draw(canvas);
    }
}