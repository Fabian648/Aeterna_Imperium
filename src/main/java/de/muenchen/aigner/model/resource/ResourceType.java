package de.muenchen.aigner.model.resource;

public enum ResourceType {
    ENERGY("Energy", "Basic power grid resource"),
    WATER("Water", "Essential for life and agriculture"),
    FOOD("Food", "Sustains population growth"),
    POWER("Power", "Imperial authority and political influence"),
    IRON("Iron", "Basic construction material"),
    GOLD("Gold", "Valuable currency and trade asset"),
    DIAMOND("Diamond", "Advanced industrial and luxury good"),
    URANIUM("Uranium", "Fissile material for energy and advanced tech");

    private final String displayName;
    private final String description;

    ResourceType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}
