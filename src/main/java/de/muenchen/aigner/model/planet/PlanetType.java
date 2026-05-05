package de.muenchen.aigner.model.planet;

// Enum (Lava, Wald, etc.)
public enum PlanetType {
    DESERT(Habitability.HARSH, 80,40,50, 30,70),
    FOREST(Habitability.EXCELLENT, 100,60,40, 20,40),
    LAVA(Habitability.HOSTILE, 70, 30, 15,70,100),
    ICE(Habitability.HARSH, 90, 40, 30, -100, 0),
    GAS_GIANT(Habitability.HOSTILE, 300, 150, 20, 30, 50),
    OCEAN(Habitability.DECENT, 110, 50, 25, 5, 20);

    public enum Habitability{
        HOSTILE, HARSH, DECENT, EXCELLENT
    }

    private final Habitability habitability;
    private final int maxSize;
    private final int minSize;
    private final int rarity;
    private final double temp_min;
    private final double temp_max;

    PlanetType(Habitability habitability, int maxSize, int minSize, int rarity, double temp_min, double temp_max) {
        this.habitability = habitability;
        this.maxSize = maxSize;
        this.minSize = minSize;
        this.rarity = rarity;
        this.temp_min = temp_min;
        this.temp_max = temp_max;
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
