package io.github.anjoismysign.poke.director;

import io.github.anjoismysign.bloblib.entities.GenericManager;
import io.github.anjoismysign.poke.Poke;

public class PokeManager extends GenericManager<Poke, PokeManagerDirector> {
    public PokeManager(PokeManagerDirector managerDirector) {
        super(managerDirector);
    }
}
