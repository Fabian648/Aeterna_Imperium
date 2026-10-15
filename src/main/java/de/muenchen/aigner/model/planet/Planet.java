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
    private double x, y, z;

    private Map<ResourceType, Integer> resources;

    public Planet(String name, PlanetType planetType, double x, double y, double z) {
        this.id = idCounter++;
        this.name = name;
        this.planetType = planetType;

        this.x = x;
        this.y = y;
        this.z = z;

        Random random = new Random();



        this.actualSize = random.nextInt((planetType.getMaxSize() - planetType.getMinSize() + 1)) + planetType.getMinSize();
        double tempRange = planetType.getTemp_max() - planetType.getTemp_min();
        this.actualTemperature = planetType.getTemp_min() + (random.nextDouble() * tempRange);
        this.population = 0; // TODO Population berechnen anhand von bewohnbarkeit und unterschiedliche Bevölkerungsgruppen wahrscheinlich Map
        this.resources = new HashMap<>();
        
        // Dynamische Ressourcen-Generierung basierend auf Typ-Affinities und Temperaturmodifikatoren
        for (Map.Entry<ResourceType, Integer> entry : planetType.getResourceAffinities().entrySet()) {
            ResourceType type = entry.getKey();
            int baseChance = entry.getValue();
            
            // Wenn Zufallswert unter der Chance liegt, wird die Ressource generiert mit einer Menge basierend auf Planetengröße
            if (random.nextInt(100) < baseChance) {
                int amount = random.nextInt(this.actualSize * 2) + 10;
                this.resources.put(type, amount);
            }
        }

    }

    public Map<ResourceType, Integer> getResources() {
        return resources;
    }

    public String getName() {
        return name;
    }

    public String getPlanetType() {
        return planetType.toString();
    }

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }
}
