package com.treasure.service;

import com.treasure.domain.Map;
import com.treasure.domain.MapElementType;
import com.treasure.domain.Treasure;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MapWriter {

    public List<String> generateLines(Map map) {
        List<String> lines = new ArrayList<>();

        lines.add("C - " + map.getWidth() + " - " + map.getHeight());

        map.getCells().stream()
                .flatMap(c -> c.getElements().stream())
                .filter(e -> e.getMapElementType() == MapElementType.MOUNTAIN)
                .forEach(m -> lines.add("M - " + m.position().x() + " - " + m.position().y()));

        map.getCells().stream()
                .flatMap(c -> c.getElements().stream())
                .filter(e -> e.getMapElementType() == MapElementType.TREASURE)
                .map(e -> (Treasure) e)
                .filter(t -> t.getCount() > 0)
                .forEach(t -> lines.add("T - " + t.position().x() + " - " + t.position().y() + " - " + t.getCount()));

        map.getAdventurers().forEach(a -> lines.add(
                "A - " + a.getName() + " - " + a.getPosition().x() + " - " +
                        a.getPosition().y() + " - " + a.getOrientation() + " - " + a.getTreasuresCollected()
        ));

        return lines;
    }

    public void writeToFile(Map map, Path path) throws IOException {
        List<String> lines = generateLines(map);
        Files.write(path, lines);
    }

}
