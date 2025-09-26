package ch.epfl.cs107.play.game.icrogue.pauses;

import ch.epfl.cs107.play.game.actor.ImageGraphics;
import ch.epfl.cs107.play.game.areagame.AreaPauseMenu;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

public abstract  class GamePauseMenu extends AreaPauseMenu {

    private ImageGraphics menu;
    @Override
    protected void drawMenu(Canvas c) {
        menu.draw(c);
    }

    /**
     *  pause abstraite
     * @param imageName nom du background a afficher
     */
    public GamePauseMenu(String imageName){
        menu = new ImageGraphics(imageName,13,13,new RegionOfInterest(0,0,100,100));
    }
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
    }
}
