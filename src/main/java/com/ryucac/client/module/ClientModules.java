package com.ryucac.client.module;

import java.util.ArrayList;
import java.util.List;

/** Registry of local-only HUD / client modules. */
public final class ClientModules {
    public static final Module COORDINATES = new Module("Coordinates", "Show current XYZ", Category.HUD, true);
    public static final Module FPS = new Module("FPS", "Show frames per second", Category.HUD, true);
    public static final Module PING = new Module("Ping", "Show connection latency", Category.HUD, false);
    public static final Module DIRECTION = new Module("Direction", "Show the direction you face", Category.HUD, false);
    public static final Module WATERMARK = new Module("Watermark", "Show the client name", Category.CLIENT, true);
    public static final Module ARRAY_LIST = new Module("ArrayList", "List enabled modules on screen", Category.CLIENT, true);

    public static final List<Module> ALL = List.of(COORDINATES, FPS, PING, DIRECTION, WATERMARK, ARRAY_LIST);

    private ClientModules() {}

    public static List<Module> inCategory(Category category) {
        List<Module> result = new ArrayList<>();
        for (Module module : ALL) {
            if (module.category() == category) result.add(module);
        }
        return result;
    }
}
