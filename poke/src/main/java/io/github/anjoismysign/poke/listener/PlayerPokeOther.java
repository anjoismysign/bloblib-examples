package io.github.anjoismysign.poke.listener;

import io.github.anjoismysign.poke.director.manager.PokeListenerManager;
import io.github.anjoismysign.poke.entity.Poker;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;

public class PlayerPokeOther extends PokeListener{
    public PlayerPokeOther(PokeListenerManager listenerManager) {
        super(listenerManager);
    }

    @EventHandler
    public void onInteract(PlayerInteractEntityEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        Entity rightClicked = event.getRightClicked();
        if (rightClicked.getType() != EntityType.PLAYER) {
            return;
        }

        Player poker = event.getPlayer();
        Player toPoke = (Player) rightClicked;
        if (poker.equals(toPoke)) {
            return;
        }
        new Poker(poker, getListenerManager().getManagerDirector()).poke(toPoke);
    }

    @Override
    public boolean checkIfShouldRegister() {
        return true;
    }
}
