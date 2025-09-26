package ch.epfl.cs107.play.game.icrogue.area.level0.rooms;

import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.icrogue.actor.npc.Fiona;
import ch.epfl.cs107.play.game.icrogue.actor.npc.ShopKeeper;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Window;

public class Level0ShopKeeper extends Level0Room{
    private ShopKeeper shopKeeper;
    public Level0ShopKeeper(DiscreteCoordinates roomCoordinates) {
        super(roomCoordinates);
        shopKeeper= new ShopKeeper(this, Orientation.DOWN, new DiscreteCoordinates(5,5));
    }
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if(super.begin(window, fileSystem)){
            this.registerActor(shopKeeper);
            return true;
        }else{
            return false;
        }
    }
}
