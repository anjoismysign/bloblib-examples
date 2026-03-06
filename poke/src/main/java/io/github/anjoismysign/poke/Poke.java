package io.github.anjoismysign.poke;

import io.github.anjoismysign.bloblib.api.BlobLibMessageAPI;
import io.github.anjoismysign.bloblib.managers.BlobPlugin;
import io.github.anjoismysign.bloblib.managers.IManagerDirector;
import io.github.anjoismysign.poke.director.PokeManagerDirector;
import io.github.anjoismysign.poke.entity.Poker;
import io.github.anjoismysign.skeramidcommands.command.Command;
import io.github.anjoismysign.skeramidcommands.command.CommandBuilder;
import io.github.anjoismysign.skeramidcommands.commandtarget.BukkitCommandTarget;
import io.github.anjoismysign.skeramidcommands.server.bukkit.BukkitAdapter;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;

public final class Poke extends BlobPlugin implements Listener {
    private PokeManagerDirector director;

    @Override
    public void onEnable() {
        director = new PokeManagerDirector(this);
        registerCommands();
    }

    @Override
    public @NotNull IManagerDirector getManagerDirector() {
        return director;
    }

    public void registerCommands(){
        Command pokeCommand = CommandBuilder.of("poke").build();
        Command giveBookCommand = pokeCommand.child("givebook");
        var onlinePlayersTarget = BukkitCommandTarget.ONLINE_PLAYERS();
        giveBookCommand.setParameters(onlinePlayersTarget);
        giveBookCommand.onExecute((permissionMessenger, args) -> {
            CommandSender sender = BukkitAdapter.getInstance().of(permissionMessenger);
            Player player = BukkitCommandTarget.ONLINE_PLAYERS().parse(args[0]);
            if (player == null) {
                BlobLibMessageAPI.getInstance()
                        .getMessage("Player.Not-Found", sender)
                        .toCommandSender(sender);
                return;
            }
            new Poker(player, director).giveBook();
        });
    }
}
