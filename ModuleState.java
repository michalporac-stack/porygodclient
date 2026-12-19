package dev.pory.client;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ModuleState {
    private final Map<String, Boolean> enabled = new LinkedHashMap<>();

    public ModuleState() {
        enabled.put("Custom HUD", true);
        enabled.put("Keystrokes", true);
        enabled.put("Coordinates", true);
        enabled.put("FPS & Ping", true);
        enabled.put("Armor HUD", true);
    }

    public boolean isEnabled(String name) {
        return enabled.getOrDefault(name, false);
    }

    public void toggle(String name) {
        enabled.put(name, !isEnabled(name));
    }

    public Map<String, Boolean> all() {
        return Map.copyOf(enabled);
    }
}
