package io.github.anjoismysign.poke.listener;

import io.github.anjoismysign.bloblib.entities.BlobListener;
import io.github.anjoismysign.poke.director.manager.PokeListenerManager;

public abstract class PokeListener implements BlobListener {
    private final PokeListenerManager listenerManager;

    public PokeListener(PokeListenerManager listenerManager) {
        this.listenerManager = listenerManager;
    }

    public PokeListenerManager getListenerManager() {
        return listenerManager;
    }
}
