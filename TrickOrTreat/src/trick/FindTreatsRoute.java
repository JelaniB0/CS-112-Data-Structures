package trick;

import java.util.*;

//done. 
public class FindTreatsRoute {


    public static void main(String[] args) {
        if (args.length < 3) {
            StdOut.println(
                    "Too few arguments. Did you put in command line arguments? If using the debugger, add args to launch.json.");
            StdOut.println(
                    "Run command: java -cp bin trick.FindTreatsRoute input1.in h1 findtreats1.out");
            return;
        }
        String inputFile = args[0];
        String sourceName = args[1];
        String outputFile = args[2];
        StdOut.setFile(outputFile);
        Graph newGraph = new Graph();
        newGraph = newGraph.buildGraph(inputFile);
        ArrayList<String> listOfHouses = new ArrayList<>();
        listOfHouses = newGraph.DFS(newGraph, sourceName, listOfHouses);
        for (int i = 0; i < listOfHouses.size(); i++){
            StdOut.print(listOfHouses.get(i) + " ");
        }
    }
}
