package io.github.anjoismysign.poke.director.manager;

import io.github.anjoismysign.poke.Poke;
import io.github.anjoismysign.poke.configuration.PokeConfiguration;
import io.github.anjoismysign.poke.director.PokeManager;
import io.github.anjoismysign.poke.director.PokeManagerDirector;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ConfigurationManager extends PokeManager {
    private PokeConfiguration configuration;

    public ConfigurationManager(PokeManagerDirector director) {
        super(director);
        reload();
    }

    public void reload() {
        Poke plugin = getPlugin();
        plugin.saveResource("config.yml", false);

        File configFile = new File(plugin.getDataFolder(), "config.yml");
        Constructor constructor = new Constructor(PokeConfiguration.class, new LoaderOptions());
        Yaml yaml = new Yaml(constructor);
        try (FileInputStream inputStream = new FileInputStream(configFile)) {
            configuration = yaml.load(inputStream);
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    public PokeConfiguration getConfiguration() {
        return configuration;
    }
}
