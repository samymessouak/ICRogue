package ch.epfl.cs107.play.game.icrogue.handler;

import ch.epfl.cs107.play.game.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.game.icrogue.ICRogueBehavior;
import ch.epfl.cs107.play.game.icrogue.actor.Connector;
import ch.epfl.cs107.play.game.icrogue.actor.ICRoguePlayer;
import ch.epfl.cs107.play.game.icrogue.actor.enemies.Turret;
import ch.epfl.cs107.play.game.icrogue.actor.enemies.Zombie;
import ch.epfl.cs107.play.game.icrogue.actor.items.*;
import ch.epfl.cs107.play.game.icrogue.actor.npc.Dog;
import ch.epfl.cs107.play.game.icrogue.actor.npc.Fiona;
import ch.epfl.cs107.play.game.icrogue.actor.npc.ShopKeeper;
import ch.epfl.cs107.play.game.icrogue.actor.projectiles.Arrow;
import ch.epfl.cs107.play.game.icrogue.actor.projectiles.Fire;

public interface ICRogueInteractionHandler extends AreaInteractionVisitor {
    default void interactWith(ICRoguePlayer player, boolean isCellInteraction) {
    }

    default void interactWith(ICRogueBehavior.ICRogueCell cell, boolean isCellInteraction) {
    }

    default void interactWith(Staff stick, boolean isCellInteraction) {
    }


    default void interactWith(Fire fireball, boolean isCellInteraction) {
    }
    default void interactWith(Connector connector, boolean isCellInteraction){

    }
    default void interactWith(Key key, boolean isCellInteraction) {
    }

    default void interactWith(Turret turret, boolean isCellInteraction) {
    }

    default void interactWith(Arrow arrow, boolean isCellInteraction) {
    }
    default void interactWith(Heart heart, boolean isCellInteraction) {

    }
    default void interactWith(Zombie zombie, boolean isCellInteraction){

    }
    default void interactWith(Dog dog, boolean isCellInteraction){

    }

    default void interactWith(Fiona other, boolean isCellInteraction) {
    }
    default void interactWith(ShopKeeper other, boolean isCellInteraction) {
    }
    default void interactWith(Gift gift, boolean isCellInteraction){

    }


    default void interactWith(Coin coin, boolean isCellInteraction){

    }


}
