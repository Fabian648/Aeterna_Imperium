package de.muenchen.aigner.model.planet;

import de.muenchen.aigner.model.resource.ResourceType;
import java.util.Map;

// Enum (Lava, Wald, etc.)
public enum PlanetType {
    DESERT(Habitability.HARSH, 80,40,50, 30,70, Map.of(ResourceType.IRON, 30, ResourceType.GOLD, 10, ResourceType.URANIUM, 15, ResourceType.ENERGY, 20)),
    FOREST(Habitability.EXCELLENT, 100,60,40, 20,40, Map.of(ResourceType.WATER, 40, ResourceType.FOOD, 50, ResourceType.ENERGY, 30, ResourceType.IRON, 10)),
    LAVA(Habitability.HOSTILE, 70, 30, 15,70,100, Map.of(ResourceType.URANIUM, 60, ResourceType.IRON, 50, ResourceType.DIAMOND, 25, ResourceType.ENERGY, 40)),
    ICE(Habitability.HARSH, 90, 40, 30, -100, 0, Map.of(ResourceType.WATER, 50, ResourceType.DIAMOND, 20, ResourceType.ENERGY, 10)),
    GAS_GIANT(Habitability.HOSTILE, 300, 150, 20, 30, 50, Map.of(ResourceType.ENERGY, 70, ResourceType.URANIUM, 40)),
    OCEAN(Habitability.DECENT, 110, 50, 25, 5, 20, Map.of(ResourceType.WATER, 60, ResourceType.FOOD, 40, ResourceType.ENERGY, 20));

    public enum Habitability{
        HOSTILE, HARSH, DECENT, EXCELLENT
    }

    private final Habitability habitability;
    private final int maxSize;
    private final int minSize;
    private final int rarity;
    private final double temp_min;
    private final double temp_max;
    private final Map<ResourceType, Integer> resourceAffinities;

    PlanetType(Habitability habitability, int maxSize, int minSize, int rarity, double temp_min, double temp_max, Map<ResourceType, Integer> resourceAffinities) {
        this.habitability = habitability;
        this.maxSize = maxSize;
        this.minSize = minSize;
        this.rarity = rarity;
        this.temp_min = temp_min;
        this.temp_max = temp_max;
        this.resourceAffinities = resourceAffinities;
    }

    public Map<ResourceType, Integer> getResourceAffinities() {
        return resourceAffinities;
    }

    public Habitability getHabitability() {
        return habitability;
    }

    public int getMaxSize() {
        return maxSize;
    }

    public int getMinSize() {
        return minSize;
    }

    public int getRarity() {
        return rarity;
    }

    public double getTemp_min() {
        return temp_min;
    }

    public double getTemp_max() {
        return temp_max;
    }
}
