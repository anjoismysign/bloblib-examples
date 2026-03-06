package io.github.anjoismysign.poke.entity;

import io.github.anjoismysign.bloblib.api.BlobLibInventoryAPI;
import io.github.anjoismysign.bloblib.entities.message.BlobMessage;
import io.github.anjoismysign.bloblib.entities.translatable.TranslatableItem;
import io.github.anjoismysign.bloblib.middleman.itemstack.ItemStackModder;
import io.github.anjoismysign.bloblib.utilities.PlayerUtil;
import io.github.anjoismysign.poke.configuration.PokeConfiguration;
import io.github.anjoismysign.poke.director.PokeManagerDirector;
import io.github.anjoismysign.poke.director.manager.PokeListenerManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public record Poker(Player player,
                    PokeManagerDirector director) {

    public void openUI(){
        BlobLibInventoryAPI inventoryAPI = BlobLibInventoryAPI.getInstance();
        inventoryAPI.selector(
                player,
                "Player",
                ()-> Bukkit.getOnlinePlayers().stream().filter(other->!other.getUniqueId().equals(player.getUniqueId())).toList(),
                selected->{
                    player.closeInventory();
                    poke(selected);
                },
                other->{
                    ItemStack clone = TranslatableItem.by("Poke.UI-Other").localize(player).getClone();
                    ItemStackModder.mod(clone).replace("%player%", other.getName());
                    return clone;
                });
    }

    public void giveBook(){
        ItemStack item = TranslatableItem.by("Poke.Book").localize(player).getClone();
        PlayerUtil.giveItemToInventoryOrDrop(player, item);
    }

    public void poke(Player other){
        PokeListenerManager listenerManager = director.getListenerManager();
        Map<Player, Long> cooldowns = listenerManager.getCooldowns();
        PokeConfiguration setup = listenerManager.getManagerDirector().getConfigurationManager().getConfiguration();
        int setupCooldownInSeconds = setup.getCooldown();
        long now = System.currentTimeMillis();

        if (cooldowns.containsKey(player)) {
            long lastPoke = cooldowns.get(player);
            long elapsed = (now - lastPoke) / 1000;

            if (elapsed < setupCooldownInSeconds) {
                long remaining = setupCooldownInSeconds - elapsed;
                BlobMessage.by("Poke.Cooldown")
                        .localize(player.getLocale())
                        .modder()
                        .replace("%seconds%", String.valueOf(remaining))
                        .get()
                        .handle(player); //handles message's audience automatically
                return;
            }
        }
        cooldowns.put(player, now);
        BlobMessage.by("Poke.Poke-Other")
                .localize(player.getLocale())
                .modder()
                .replace("%player%", other.getName())
                .get()
                .handle(player); //handles message's audience automatically


        BlobMessage.by("Poke.Poked")
                .localize(other.getLocale())
                .modder()
                .replace("%player%", player.getName())
                .get()
                .handle(other); //handles message's audience automatically
    }
}
