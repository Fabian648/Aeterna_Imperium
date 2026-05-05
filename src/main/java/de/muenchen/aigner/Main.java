package de.muenchen.aigner;


import de.muenchen.aigner.core.GameState;
import de.muenchen.aigner.factory.GalaxyGenerator;
import de.muenchen.aigner.model.planet.Planet;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// Der Einstiegspunkt (Game Loop)
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Initializing  Aeterna Imperium ---");

        GameState gameState = new GameState();
        GalaxyGenerator galaxyGenerator = new GalaxyGenerator();

        int totalPlanets = 100_000;
        galaxyGenerator.generateGalaxy(gameState, totalPlanets);

        System.out.println("Generation complete.");
        List<Planet> localPlanets = gameState.getPlanetsInProximity(0,0,0);
        System.out.println("Planets near Sector Center: " + localPlanets.size());
        for (int i = 0; i < Math.min(5, localPlanets.size()); i++) {
            Planet p = localPlanets.get(i);
            System.out.println(String.format("- %s (%s) at [%.2f, %.2f, %.2f]",
                    p.getName(), p.getPlanetType(), p.getX(), p.getY(), p.getZ()));
        }
    }
}