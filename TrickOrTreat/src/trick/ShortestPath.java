package trick;

import java.util.*;


public class ShortestPath {
    public static void main(String[] args) {
        if (args.length < 3) {
            StdOut.println(
                    "Too few arguments. Did you put in command line arguments? If using the debugger, add args to launch.json.");
            StdOut.println(
                    "Execute: java -cp bin trick.ShortestPath input1.in h1 shortestpaths1.out");
            return;
        }
        String inputFile = args[0];
        String sourceName = args[1];
        String outputFile = args[2];
        StdOut.setFile(outputFile);
        Graph newGraph = new Graph();
        newGraph = newGraph.buildGraph(inputFile);
        HashMap<String, String> predMap = newGraph.getShortestRoute(newGraph, sourceName); 
        for (String key : predMap.keySet()){
            StdOut.println(key + " " + predMap.get(key));

        }
    }
}
