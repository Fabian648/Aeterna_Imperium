package de.muenchen.aigner.model.faction;

import de.muenchen.aigner.model.planet.Planet;

import java.util.ArrayList;
import java.util.List;

public class Governor {
    private String name;
    private double greed;     // 0.0 to 1.0 (affects corruption / resource leakage)
    private double loyalty;   // 0.0 to 1.0 (affects rebellion risk)
    private List<Planet> assignedPlanets;

    public Governor(String name, double greed, double loyalty) {
        this.name = name;
        this.greed = Math.max(0.0, Math.min(1.0, greed));
        this.loyalty = Math.max(0.0, Math.min(1.0, loyalty));
        this.assignedPlanets = new ArrayList<>();
    }

    public void assignPlanet(Planet planet) {
        if (!assignedPlanets.contains(planet)) {
            assignedPlanets.add(planet);
        }
    }

    public void removePlanet(Planet planet) {
        assignedPlanets.remove(planet);
    }

    public String getName() {
        return name;
    }

    public double getGreed() {
        return greed;
    }

    public double getLoyalty() {
        return loyalty;
    }

    public List<Planet> getAssignedPlanets() {
        return assignedPlanets;
    }
}
