package de.muenchen.aigner.factory;

import de.muenchen.aigner.core.GameState;
import de.muenchen.aigner.model.planet.Planet;
import de.muenchen.aigner.model.planet.PlanetType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GalaxyGenerator {

    private final Random random = new Random();

    public void generateGalaxy(GameState state, int planetCount) {
        double radius = 3000.0; // Radius der Galaktischen Scheibe
        double height = 400.0;  // Dicke der Scheibe

        for (int i = 0; i < planetCount; i++) {
            PlanetType type = pickRandomType();
            String name = generateRandomName();

            // Spiral/Disc Distribution (Zylinderkoordinaten in Kartesische umgerechnet)
            double r = radius * Math.sqrt(random.nextDouble()); // Quadratwurzel für gleichmäßigere Flächenverteilung
            double theta = random.nextDouble() * 2 * Math.PI;   // Winkel im Kreis

            double x = r * Math.cos(theta);
            double y = r * Math.sin(theta);
            double z = (random.nextDouble() - 0.5) * height;    // Flache Scheibe in Z

            Planet p = new Planet(name, type, x, y, z);
            state.addPlanet(p);
        }
    }

    private PlanetType pickRandomType() {
        int totalWeight = 0;
        for (PlanetType type : PlanetType.values()) {
            totalWeight += type.getRarity();
        }

        int roll = random.nextInt(totalWeight);
        int currentWeight = 0;

        for (PlanetType type : PlanetType.values()) {
            currentWeight += type.getRarity();
            if (roll < currentWeight) {
                return type;
            }
        }
        return PlanetType.FOREST; // Fallback
    }

    private String generateRandomName() {
        String[] prefixes = {"Sigma", "Alpha", "Omega", "Terra", "Khor", "Belial", "Golgatha"};
        String[] suffixes = {"Prime", "Secundus", "Minor", "Major", "IX", "V", "VII"};

        return prefixes[random.nextInt(prefixes.length)] + " " +
                suffixes[random.nextInt(suffixes.length)] + "-" +
                random.nextInt(999);
    }
}