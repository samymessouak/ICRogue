package ch.epfl.cs107.play.game.icrogue.actor.projectiles;

public interface Consumable {
    void consume(); // pour determiner si il faut supprimer l'item de l'aire
    boolean isConsumed(); // pour determiner si l'item doit être supprime ou pas


}
