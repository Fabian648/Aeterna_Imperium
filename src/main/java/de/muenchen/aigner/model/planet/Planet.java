package de.muenchen.aigner.model.planet;

import de.muenchen.aigner.model.resource.ResourceType;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Planet {
    private static int idCounter = 0;
    private int id;
    private String name;
    private PlanetType planetType;
    private int actualSize;
    private double actualTemperature;
    private long population;

    Random random = new Random();

    private Map<ResourceType, Integer> resources;

    public Planet(PlanetType planetType) {
        this.id = idCounter++;
        this.name = ""; // TODO Namen generieren
        this.planetType = planetType;

        this.actualSize = random.nextInt((planetType.getMaxSize() - planetType.getMinSize() + 1)) + planetType.getMinSize();
        this.actualTemperature =  random.nextDouble((planetType.getTemp_max() - planetType.getTemp_min() + 1)) + planetType.getTemp_min();
        this.population = 0; // TODO Population berechnen anhand von bewohnbarkeit und unterschiedliche Bevölkerungsgruppen wahrscheinlich Map
        this.resources = new HashMap<>(); // TODO random berechenn welche Resource vorhadnen ist

    }
}
