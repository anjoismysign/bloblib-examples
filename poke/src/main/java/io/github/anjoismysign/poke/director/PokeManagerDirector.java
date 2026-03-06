package io.github.anjoismysign.poke.director;

import io.github.anjoismysign.bloblib.entities.GenericManagerDirector;
import io.github.anjoismysign.poke.Poke;
import io.github.anjoismysign.poke.director.manager.ConfigurationManager;
import io.github.anjoismysign.poke.director.manager.PokeListenerManager;

public class PokeManagerDirector extends GenericManagerDirector<Poke> {
    private final ConfigurationManager configurationManager;
    private final PokeListenerManager listenerManager;

    public PokeManagerDirector(Poke plugin) {
        super(plugin);
        registerBlobMessage("es_es/poke_lang.yml");
        registerTranslatableItem("es_es/poke_translatable_items.yml");
        configurationManager = new ConfigurationManager(this);
        listenerManager = new PokeListenerManager(this);
    }

    @Override
    public void reload(){
        configurationManager.reload();
        listenerManager.reload();
    }

    public ConfigurationManager getConfigurationManager() {
        return configurationManager;
    }

    public PokeListenerManager getListenerManager() {
        return listenerManager;
    }
}
