package de.muenchen.aigner.model.resource;

import java.util.EnumMap;
import java.util.Map;

public class Stockpile {
    private Map<ResourceType, Integer> resources;

    public Stockpile() {
        this.resources = new EnumMap<>(ResourceType.class);
        for (ResourceType type : ResourceType.values()) {
            resources.put(type, 0);
        }
    }

    public int getResource(ResourceType type) {
        return resources.getOrDefault(type, 0);
    }

    public void addResource(ResourceType type, int amount) {
        if (amount > 0) {
            resources.put(type, getResource(type) + amount);
        }
    }

    public boolean removeResource(ResourceType type, int amount) {
        int current = getResource(type);
        if (current >= amount) {
            resources.put(type, current - amount);
            return true;
        }
        return false;
    }

    public Map<ResourceType, Integer> getAllResources() {
        return resources;
    }
}
