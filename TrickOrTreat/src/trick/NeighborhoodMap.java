package trick;

import java.util.*;

public class NeighborhoodMap {
    public static void main(String[] args) {
        if (args.length < 2) {
            StdOut.println(
                    "Too few arguments. Did you put in command line arguments? If using the debugger, add args to launch.json.");
            StdOut.println(
                    "Execute: java -cp bin trick.NeighborhoodMap <neighborhoodmap INput file> <neighborhoodmap OUTput file>");
            return;
        }

        String inputFile = args[0];
        String outputFile = args[1];
        StdOut.setFile(outputFile);
        Graph newGraph = new Graph();
        newGraph = newGraph.buildGraph(inputFile);

        //prints graph features. 
        HashMap<String, ArrayList<Candy>> candyHashMap = newGraph.getCandyHashMap();
        for (String key : candyHashMap.keySet()){
            ArrayList <Candy> listOfCandies = candyHashMap.get(key);
            StdOut.print(key);
            for (int i = 0; i < listOfCandies.size(); i++){
                StdOut.print(" " + listOfCandies.get(i).getCandyName() + " " + listOfCandies.get(i).getAmount());
            }
            StdOut.println("");
        }
        HashMap<String, LinkedList<House>> houseHashMap = newGraph.getHouseHashMap();
        for (String key : houseHashMap.keySet()){
            LinkedList <House> houseEdges = houseHashMap.get(key);
            StdOut.print(key);
            for (int i = 0; i < houseEdges.size(); i++){
                StdOut.print(" " + houseEdges.get(i).getName() + " " + houseEdges.get(i).getWeight());
            }
            StdOut.println(" ");
        }
        // LinkedList<House> newList = newGraph.adjacentEdges("h1"); //testing to see if return adjacent edges works (it does).
        // for (int i = 0; i < newList.size(); i++){
        //     StdOut.println(newList.get(i).getName());
        // }
    }
}
