package de.muenchen.aigner.model.faction;

import de.muenchen.aigner.model.planet.Planet;
import de.muenchen.aigner.model.resource.Stockpile;

import java.util.ArrayList;
import java.util.List;

public class Faction {
    private String name;
    private String leaderName;
    private Planet capitalPlanet;
    private List<Planet> controlledPlanets;
    private List<Governor> governors;
    private Stockpile stockpile;

    public Faction(String name, String leaderName, Planet capitalPlanet) {
        this.name = name;
        this.leaderName = leaderName;
        this.capitalPlanet = capitalPlanet;
        this.controlledPlanets = new ArrayList<>();
        this.governors = new ArrayList<>();
        this.stockpile = new Stockpile();

        if (capitalPlanet != null) {
            controlledPlanets.add(capitalPlanet);
        }
    }

    public void addPlanet(Planet planet) {
        if (!controlledPlanets.contains(planet)) {
            controlledPlanets.add(planet);
        }
    }

    public void removePlanet(Planet planet) {
        controlledPlanets.remove(planet);
    }

    public String getName() {
        return name;
    }

    public String getLeaderName() {
        return leaderName;
    }

    public Planet getCapitalPlanet() {
        return capitalPlanet;
    }

    public void setCapitalPlanet(Planet capitalPlanet) {
        this.capitalPlanet = capitalPlanet;
    }

    public List<Planet> getControlledPlanets() {
        return controlledPlanets;
    }

    public List<Governor> getGovernors() {
        return governors;
    }

    public Stockpile getStockpile() {
        return stockpile;
    }
}
