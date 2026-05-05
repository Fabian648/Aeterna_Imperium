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
        double range = 5000.0;

        for (int i = 0; i < planetCount; i++) {
            PlanetType type = pickRandomType();
            String name = generateRandomName();

            // Zufällige 3D-Koordinaten im Raum
            double x = (random.nextDouble() - 0.5) * range;
            double y = (random.nextDouble() - 0.5) * range;
            double z = (random.nextDouble() - 0.5) * range;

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