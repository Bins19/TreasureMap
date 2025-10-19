package com.treasure;

import com.treasure.domain.Map;
import com.treasure.service.MapParser;
import com.treasure.service.MapSimulator;
import com.treasure.service.MapWriter;

import java.io.IOException;
import java.nio.file.Path;

public class TreasureMap {

    public static void main(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException("Usage: java TreasureMap <inputFile> <outputFile>");
        }

        String inputFile = args[0];
        String outputFile = args[1];

        try {
            MapParser mapParser = new MapParser();
            Map map = mapParser.parseFile(inputFile);

            MapSimulator simulator = new MapSimulator();
            simulator.run(map);

            MapWriter writer = new MapWriter();
            writer.writeToFile(map, Path.of(outputFile));
            System.out.println("Simulation done");
        } catch (IOException e) {
            System.err.println("File read/write error : " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error during simulation : " + e.getMessage());
        }
    }

}
