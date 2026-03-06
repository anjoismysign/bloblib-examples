package io.github.anjoismysign.poke.director.manager;

import io.github.anjoismysign.bloblib.entities.ListenerManager;
import io.github.anjoismysign.poke.director.PokeManagerDirector;
import io.github.anjoismysign.poke.listener.PlayerPokeOther;
import io.github.anjoismysign.poke.listener.PlayerUseBook;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.WeakHashMap;

public class PokeListenerManager extends ListenerManager {
    private final PokeManagerDirector managerDirector;
    private final Map<Player, Long> cooldowns = new WeakHashMap<>();

    public PokeListenerManager(PokeManagerDirector managerDirector) {
        super(managerDirector);
        this.managerDirector = managerDirector;
        add(new PlayerPokeOther(this));
        add(new PlayerUseBook(this));

        reload();
    }

    @Override
    public PokeManagerDirector getManagerDirector() {
        return managerDirector;
    }

    public Map<Player, Long> getCooldowns() {
        return cooldowns;
    }
}
