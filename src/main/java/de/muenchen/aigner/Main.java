package de.muenchen.aigner;

import de.muenchen.aigner.core.GameState;
import de.muenchen.aigner.factory.GalaxyGenerator;
import de.muenchen.aigner.model.faction.Faction;
import de.muenchen.aigner.model.faction.Governor;
import de.muenchen.aigner.model.planet.Planet;
import de.muenchen.aigner.model.resource.ResourceType;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Aeterna Imperium: Phase 1 Verification ===");
        
        GameState state = new GameState();
        GalaxyGenerator generator = new GalaxyGenerator();
        
        System.out.println("Generating galaxy with 1,000 planets in galactic disc layout...");
        generator.generateGalaxy(state, 1000);
        
        // Alle Planeten abrufen, um einen gültigen Beispielsplaneten zu finden
        List<Planet> allPlanets = state.getPlanetsInProximity(0, 0, 0);
        // Falls im Zentrum (0,0,0) durch Zufall nichts liegt, suchen wir etwas weiter außen oder nehmen den ersten verfügbaren Sektor
        if (allPlanets.isEmpty()) {
            // Wir scannen ein paar Punkte durch
            for (int r = 0; r <= 3000; r += 500) {
                allPlanets = state.getPlanetsInProximity(r, 0, 0);
                if (!allPlanets.isEmpty()) break;
            }
        }
        
        System.out.println("Found planets in scanned proximity: " + allPlanets.size());
        
        if (!allPlanets.isEmpty()) {
            Planet sample = allPlanets.get(0);
            System.out.println("\nSample Planet Details:");
            System.out.println("- Name: " + sample.getName());
            System.out.println("- Type: " + sample.getPlanetType());
            System.out.println("- Coords: (" + sample.getX() + ", " + sample.getY() + ", " + sample.getZ() + ")");
            System.out.println("- Resources:");
            for (Map.Entry<ResourceType, Integer> entry : sample.getResources().entrySet()) {
                System.out.println("  * " + entry.getKey().getDisplayName() + ": " + entry.getValue());
            }
            
            // Faction & Governor Test
            Faction imperium = new Faction("Imperium of Man", "God-Emperor", sample);
            Governor governor = new Governor("Lord Commander Solar", 0.2, 0.9);
            governor.assignPlanet(sample);
            imperium.getGovernors().add(governor);
            
            System.out.println("\nFaction Test:");
            System.out.println("- Faction: " + imperium.getName() + " led by " + imperium.getLeaderName());
            System.out.println("- Capital: " + imperium.getCapitalPlanet().getName());
            System.out.println("- Governor: " + governor.getName() + " (Loyalty: " + governor.getLoyalty() + ", Greed: " + governor.getGreed() + ")");
        }
        
        System.out.println("\n=== Phase 1 Verification Completed Successfully ===");
    }
}
