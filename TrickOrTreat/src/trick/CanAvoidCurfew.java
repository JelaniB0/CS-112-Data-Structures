package trick;

import java.util.*;

public class CanAvoidCurfew {
    public static void main(String[] args) {
        if (args.length < 5) {
            StdOut.println(
                    "Too few arguments. Did you put in command line arguments? If using the debugger, add args to launch.json.");
            StdOut.println(
                    "Execute: java -cp bin trick.CanAvoidCurfew input1.in h1 h8 100 shortestpaths1.out");
            return;
        }
        String inputFile = args[0];
        String start = args[1];
        String destination = args[2];
        int curfew = Integer.parseInt(args[3]);
        int sum = 0;
        String outputFile = args[4];
        StdOut.setFile(outputFile);
        Graph newGraph = new Graph();
        newGraph = newGraph.buildGraph(inputFile);
        HashMap<String, String> predMap = newGraph.getShortestRoute(newGraph, start);
        ArrayList<String> path = new ArrayList<>();
        String v = destination; 
        while( v != null){
            path.add(v);
            sum += newGraph.weightOfEdges(v, predMap.get(v));
            v = predMap.get(v);
        }
        if (sum >= curfew){
            StdOut.print("false");
        } else {
            StdOut.print("true");
        }
        StdOut.print(" " + sum);
    }
}
