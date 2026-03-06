package io.github.anjoismysign.poke.listener;

import io.github.anjoismysign.bloblib.entities.translatable.TranslatableItem;
import io.github.anjoismysign.poke.director.manager.PokeListenerManager;
import io.github.anjoismysign.poke.entity.Poker;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

public class PlayerUseBook extends PokeListener{
    public PlayerUseBook(PokeListenerManager listenerManager) {
        super(listenerManager);
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        Action action = event.getAction();
        if (action != Action.RIGHT_CLICK_AIR && action != Action.RIGHT_CLICK_BLOCK){
            return;
        }
        @Nullable ItemStack item = event.getItem();
        @Nullable TranslatableItem translatableItem = TranslatableItem.byItemStack(item);
        if (translatableItem == null){
            return;
        }
        if (!translatableItem.identifier().equals("Poke.Book")){
            return;
        }
        Player poker = event.getPlayer();
        new Poker(poker, getListenerManager().getManagerDirector()).openUI();
    }

    @Override
    public boolean checkIfShouldRegister() {
        return true;
    }
}
