package trick;
import java.util.*;

public class Graph {
    public HashMap<String, LinkedList<House>> adjacencyList; //linkedlist of houses connected to each house.
    public HashMap<String, ArrayList<Candy>> candyList; //arraylist of candies connected to each house. 

    public Graph(){
        this.adjacencyList = new HashMap<>();
        this.candyList = new HashMap<>();
    }

    public void addV(String name, int weight){
        if (weight == 0){
            adjacencyList.putIfAbsent(name, new LinkedList<House>());
        }
    }

    public void addE(String arrivalHouse, String destinationHouse, int weight){
        if (weight != 0){
            if (!adjacencyList.containsKey(arrivalHouse)){
                addV(arrivalHouse, 0);
                adjacencyList.get(arrivalHouse).add(new House(destinationHouse, weight));
            } else {
                boolean isPresent = false;
                for (int i = 0; i < adjacencyList.get(arrivalHouse).size(); i++){
                    String compareName = adjacencyList.get(arrivalHouse).get(i).getName();
                    if (compareName.equals(destinationHouse)){
                        isPresent = true;
                        break;
                    }
               }
               if (!isPresent){
                adjacencyList.get(arrivalHouse).add(new House(destinationHouse, weight));
               }
            }
        }
    }

    public LinkedList<House> adjacentEdges(String vertex){ //returns an arraylist of edges
        return adjacencyList.get(vertex);
    }

    public void addCandy(String house, String candy, int amount){
        candyList.putIfAbsent(house, new ArrayList<Candy>());
        ArrayList<Candy> listOfCandies = candyList.get(house);
        boolean isPresent = false;
        for (int i = 0; i < listOfCandies.size(); i++){
            if (listOfCandies.get(i).getCandyName().equals(candy)){
                isPresent = true;
                break;
            }
        }
        if (!isPresent){
            listOfCandies.add(new Candy(candy, amount));
        }
    }

    public HashMap<String, ArrayList<Candy>> getCandyHashMap(){
        return candyList;
    }

    public HashMap<String, LinkedList<House>> getHouseHashMap(){
        return adjacencyList;
    }

    public Graph buildGraph(String filename){ //builds graph for later use. 
        StdIn.setFile(filename);
        Graph newGraph = new Graph();
        //copy and paste this code back into neighorhoodmap.java in the event that the code no longer works cuz I deleted it in the neighborhood java file. 
        int numOfHouses = StdIn.readInt();
        for (int i = 0; i < numOfHouses; i++){
            StdIn.readLine();
            String houseName = StdIn.readString();
            newGraph.addV(houseName, 0);
            int numOfCandies = StdIn.readInt();
            for (int j = 0; j < numOfCandies; j++){
                newGraph.addCandy(houseName, StdIn.readString(), StdIn.readInt());
            }
        }

        StdIn.readLine();
        int numOfEdges = StdIn.readInt();
        for (int i = 0; i < numOfEdges; i++){
            StdIn.readLine();
            String u = StdIn.readString();
            String v = StdIn.readString();
            int weight = StdIn.readInt();
            newGraph.addE(u, v, weight); //creates an undirected edge between 2 vertices. 
            newGraph.addE(v, u, weight);
        }
        return newGraph;
    }

    public ArrayList<String> DFS(Graph G, String source, ArrayList<String> connectedHouses){ //does DFS search for a graph and returns houses connected to a vertex. 
        connectedHouses.add(source);
        for (int i = 0; i < G.adjacentEdges(source).size(); i++){
          if (!connectedHouses.contains(G.adjacentEdges(source).get(i).getName())){
             DFS(G, G.adjacentEdges(source).get(i).getName(), connectedHouses);
          }
        }
        return connectedHouses;
     }

     public ArrayList<String> BFS(Graph G, String source, String goal){
        Queue<String> queue = new LinkedList<>();
        ArrayList<String> marked = new ArrayList<>(); 
        HashMap<String, String> edgeTo = new HashMap<>(); //hashmap better choice than arraylist, actually mapped paths. 
        ArrayList<String> returnList = new ArrayList<>();

        edgeTo.put(source, null);
        queue.add(source);
        marked.add(source);
        String v;

        while (!queue.isEmpty()){
            v = queue.remove();

            if (v.equals(goal)){
                break;
            }


            for (int i = 0; i < G.adjacentEdges(v).size(); i++){
                if (!marked.contains(G.adjacentEdges(v).get(i).getName())){
                    queue.add(G.adjacentEdges(v).get(i).getName());
                    marked.add(G.adjacentEdges(v).get(i).getName());
                    edgeTo.put(G.adjacentEdges(v).get(i).getName(), v);
                 }
            }
        }
        v = goal;

        //safeguard incase there is no path to a goal.
        if (!edgeTo.containsKey(goal)){
            return returnList;
        }

        while ( v != null){
            returnList.add(v);
            v = edgeTo.get(v);
        }
        Collections.reverse(returnList);
        return returnList;
     }

     public int weightOfEdges(String e1, String e2){ //gets weight between 2 edges. 
        int weightValue = 0;
        LinkedList<House> housesToSearch = adjacencyList.get(e1);
        for (int i = 0; i < housesToSearch.size(); i++){
            if (housesToSearch.get(i).getName().equals(e2)){
                weightValue = housesToSearch.get(i).getWeight();
            }
        }
        return weightValue;
     }

     public HashMap<String, String> getShortestRoute(Graph G, String source){
        HashMap<String, String> pred = new HashMap<>();
        ArrayList<String> fringe = new ArrayList<>();
        ArrayList<String> done = new ArrayList<>();
        HashMap<String, Double> distance = new HashMap<>();

        for (String key : adjacencyList.keySet()){
            if (key.equals(source)){
                distance.put(key, 0.0);
                pred.put(key, null);
                fringe.add(key);
            }else{
                distance.put(key, Double.POSITIVE_INFINITY);
                pred.put(key, null);
            }
        }
        while(!fringe.isEmpty()){
            double min = Double.POSITIVE_INFINITY;
            String m = null;
            for (String key : distance.keySet()){
                if (distance.get(key) < min && fringe.contains(key)){
                    min = distance.get(key);
                    m = key;
                }
            }
            for (int i = 0; i < fringe.size(); i++){
                if (m.equals(fringe.get(i))){
                    fringe.remove(i);
                    done.add(m);
                    break;
                }
            }
             LinkedList<House> Neighbors = adjacencyList.get(m);
             for (int i = 0; i < Neighbors.size(); i++){
                if (!done.contains(Neighbors.get(i).getName())){
                    if (distance.get(Neighbors.get(i).getName()).equals(Double.POSITIVE_INFINITY)){
                        distance.put(Neighbors.get(i).getName(), distance.get(m) + weightOfEdges(m, Neighbors.get(i).getName())); //could have just added Neighors.get(i).getWeight directly? 
                        fringe.add(Neighbors.get(i).getName());
                        pred.put(Neighbors.get(i).getName(), m);
                    }else if (distance.get(Neighbors.get(i).getName()) > distance.get(m) + weightOfEdges(m, Neighbors.get(i).getName())){
                        distance.put(Neighbors.get(i).getName(), distance.get(m) + weightOfEdges(m, Neighbors.get(i).getName()));
                        pred.put(Neighbors.get(i).getName(), m);
                    }
                }
             }
        }
        return pred;
    }
}
