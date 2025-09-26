package ch.epfl.cs107.play.game.icrogue.area.level0.rooms;

import ch.epfl.cs107.play.game.icrogue.actor.Item;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;

public abstract class Level0ItemRoom extends Level0Room{
    private final List<Item> itemList = new ArrayList<>(); // liste l'ensemble des items

    /**
     * Room contenant des items de tout type
     * @param roomCoordinates
     */
    public Level0ItemRoom(DiscreteCoordinates roomCoordinates) {
        super(roomCoordinates);
    }

    protected void addItem(Item item){
        itemList.add(item);
    } // ajouter un item a la liste

    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            // Set the behavior map
            for(Item item : itemList) {
                registerActor(item);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean isOn() {
        return (super.isOn() && itemsCollected());
    }

    @Override
    public boolean isOff() {
        return (super.isOff() && !itemsCollected());
    }

    /**
     * Determine si l'sensemble des items ont ete collectes
     * @return
     */
    private boolean itemsCollected(){
        for(Item item : itemList) {
            if(!item.isCollected()){ return false;}
        }
        return true;
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

    }
}
