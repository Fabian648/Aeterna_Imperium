package de.muenchen.aigner.core;


import de.muenchen.aigner.model.planet.Planet;
import de.muenchen.aigner.util.SectorCoords;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Hält alle Daten der aktuellen Session
public class GameState {
    // 100.000 Planeten schnell nach Regionen sortiert
    private Map<SectorCoords, List<Planet>> sectors = new HashMap<>();
    private static final int SECTOR_SIZE = 100; // Größe eines Sektor-Würfels

    public void addPlanet(Planet p) {
        SectorCoords coords = getSectorForPosition(p.getX(), p.getY(), p.getZ());
        sectors.computeIfAbsent(coords, k -> new ArrayList<>()).add(p);
    }

    public SectorCoords getSectorForPosition(double x, double y, double z) {
        return new SectorCoords(
                (int) Math.floor(x / SECTOR_SIZE),
                (int) Math.floor(y / SECTOR_SIZE),
                (int) Math.floor(z / SECTOR_SIZE)
        );
    }


    public List<Planet> getPlanetsInProximity(double x, double y, double z) {
        List<Planet> nearbyPlanets = new ArrayList<>();
        SectorCoords center = getSectorForPosition(x, y, z);

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    SectorCoords current = new SectorCoords(
                            center.x() + dx,
                            center.y() + dy,
                            center.z() + dz
                    );

                    List<Planet> sectorContent = sectors.get(current);
                    if (sectorContent != null) {
                        nearbyPlanets.addAll(sectorContent);
                    }
                }
            }
        }
        return nearbyPlanets;
    }
}