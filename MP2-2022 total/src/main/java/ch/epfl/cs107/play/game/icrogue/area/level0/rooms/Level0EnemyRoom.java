package ch.epfl.cs107.play.game.icrogue.area.level0.rooms;

import ch.epfl.cs107.play.game.icrogue.actor.enemies.Enemy;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;
public abstract class Level0EnemyRoom extends Level0Room{

    private final List<Enemy> enemyList = new ArrayList<>();  // liste des ennemis encore en vie

    /**
     * Room containing enemies of any type
     * @param roomCoordinates
     */
    public Level0EnemyRoom(DiscreteCoordinates roomCoordinates) {
        super(roomCoordinates);
    }
    protected void addEnemy(Enemy enemy){
        enemyList.add(enemy); // rajoute l'ennemi a la liste d'ennemis
    }

    @Override
    public boolean isOn() {
        return super.isOn() && enemSlayn();
    }

    @Override
    public boolean isOff() {
        return !isOn();
    }

    /**
     * @return si tous les ennemis ont été tues ou pas
     */
    private boolean enemSlayn(){
        boolean slayn = true;
        for(Enemy enemy : enemyList){
            if(enemy.isAlive()){
                slayn = false;
                break;
            }
        }
        return slayn;
    }


    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if(super.begin(window, fileSystem)){
            for(Enemy enemy : enemyList){
                enemy.enterArea(this,enemy.getCurrentCells().get(0));
            }
            return true;
        }
        return false;
    }
}
