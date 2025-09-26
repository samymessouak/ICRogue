package ch.epfl.cs107.play.game.icrogue.area.level0.rooms;

import ch.epfl.cs107.play.game.areagame.actor.Orientation;
import ch.epfl.cs107.play.game.icrogue.ICRogue;
import ch.epfl.cs107.play.game.icrogue.actor.ICRoguePlayer;
import ch.epfl.cs107.play.game.icrogue.actor.enemies.Zombie;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
public class Level0Boss extends Level0EnemyRoom{

    Zombie boss = new Zombie(this, Orientation.DOWN,new DiscreteCoordinates(5,5)); // l'acteur boss

    /**
     * crée la salle du boss
     * @param roomCoordinates
     */
    public Level0Boss(DiscreteCoordinates roomCoordinates) {
        super(roomCoordinates);
        addEnemy(boss);
    }

}
