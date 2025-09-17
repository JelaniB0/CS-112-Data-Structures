package trick;

import java.util.*;


public class PathToMostCandy {
    public static void main(String[] args) {
        if (args.length < 4) {
            StdOut.println(
                    "Too few arguments. Did you put in command line arguments? If using the debugger, add args to launch.json.");
            StdOut.println(
                    "execute: java -cp bin trick.PathToMostCandy input1.in h1 KitKat mostcandy1.out");
            return;
        }
        String inputFile = args[0];
        String sourceName = args[1];
        String desiredCandy = args[2];
        String outputFile = args[3];
        StdOut.setFile(outputFile);
        Graph newGraph = new Graph();
        newGraph = newGraph.buildGraph(inputFile);
        ArrayList<String> listOfHouses = new ArrayList<>();
        listOfHouses = newGraph.DFS(newGraph, sourceName, listOfHouses);
        HashMap<String, ArrayList<Candy>> candyHashMap = newGraph.getCandyHashMap();
        int highestAmount = -1;
        int saveindex = 0;
        for (int i = 0; i < listOfHouses.size(); i++){
            ArrayList <Candy> listOfCandies = candyHashMap.get(listOfHouses.get(i));
            for (int j = 0; j < listOfCandies.size(); j++){
                if (listOfCandies.get(j).getCandyName().equals(desiredCandy) && listOfCandies.get(j).getAmount() > highestAmount){
                    highestAmount = listOfCandies.get(j).getAmount();
                    saveindex = i;
                    break;
                }
            }
        }
        ArrayList<String> shortestPath = new ArrayList<>();
        shortestPath = newGraph.BFS(newGraph, sourceName, listOfHouses.get(saveindex));
        for (int i = 0; i < shortestPath.size(); i++){
            StdOut.print(shortestPath.get(i) + " ");
        }
    }
}
