package com.ryucac.client.config;

import com.ryucac.client.module.ClientModules;
import com.ryucac.client.module.Module;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Saves and loads module on/off states in config/ryucacclient.properties. */
public final class ConfigManager {
    private ConfigManager() {}

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("ryucacclient.properties");
    }

    public static void load() {
        Path path = file();
        if (!Files.exists(path)) return;
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(path)) {
            props.load(in);
        } catch (IOException ignored) {
            return;
        }
        for (Module module : ClientModules.ALL) {
            String value = props.getProperty("module." + module.name());
            if (value != null) module.setEnabled(Boolean.parseBoolean(value));
        }
    }

    public static void save() {
        Properties props = new Properties();
        for (Module module : ClientModules.ALL) {
            props.setProperty("module." + module.name(), Boolean.toString(module.isEnabled()));
        }
        try (OutputStream out = Files.newOutputStream(file())) {
            props.store(out, "Ryucac Client settings");
        } catch (IOException ignored) {
            // Settings simply will not persist this time.
        }
    }
}
