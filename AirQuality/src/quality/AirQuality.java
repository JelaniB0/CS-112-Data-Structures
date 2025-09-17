package quality;

import java.util.ArrayList;

/**
 * This class represents the AirQuality system which populates a hashtable with states and counties 
 * and calculates various statistics related to air quality.
 * 
 * This class is a part of the AirQuality project.
 * 
 * @author Anna Lu
 * @author Srimathi Vadivel
 */

public class AirQuality {

    private State[] states; // hash table used to store states. This HT won't need rehashing.

    /**
     * **DO NOT MODIFY THIS METHOD**
     * Constructor creates a table of size 10.
     */

    public AirQuality () {
        states  = new State[10];
    }     

    /**
     ** *DO NOT MODIFY THIS METHOD**
     * Returns the hash table.
     * @return the value held to represent the hash table
     */
    public State[] getHashTable() {
        return states;
    }
    
    /**
     * 
     * DO NOT UPDATE THIS METHOD
     * 
     * This method populates the hashtable with the information from the inputFile parameter.
     * It is expected to insert a state and then the counties into each state.
     * 
     * Once a state is added, use the load factor to check if a resize of the hash table
     * needs to occur.
     * 
     * @param inputLine A line from the inputFile with the following format:
     * State Name,County Name,AQI,Latitude,Longitude,Pollutant Name,Color
     */

    public void buildTable ( String inputFile ) {
        
        StdIn.setFile(inputFile); // opens the inputFile to be read
        StdIn.readLine();         // skips header
        
        while ( !StdIn.isEmpty() ) {

            String line = StdIn.readLine(); 
            State s = addState( line );
            addCountyAndPollutant(s, line );
        }
    }
    
    /**
     * Inserts a single State into the hash table states.
     * 
     * Note: No duplicate states allowed. If the state is already present, simply
     * return the State object. Otherwise, insert at the front of the list.
     * 
     * @param inputLine A line from the inputFile with the following format:
     * State Name,County Name,AQI,Latitude,Longitude,Pollutant Name,Color
     * 
     * USE: Math.abs("State Name".hashCode()) as the key into the states hash table.
     * USE: hash function as: hash(key) = key % array length
     * 
     * @return the State object if already present in the table or the newly created
     * State object inserted.
     */

     //completed at 2:12 PM.
    public State addState ( String inputLine ) {
        String[] token = inputLine.split(",");
        String stateName = token[0];
        State ptr = null;
        int key = Math.abs((stateName.hashCode()));
        int hashkey = key % states.length;
            ptr = states[hashkey];
            while (ptr != null){
                if (ptr.getName().equals(stateName)){
                    return ptr;
                } else {
                    ptr = ptr.getNext();
                }
            }
        // County newCounty = new County("Test", 1, 1, null);
        State newState = new State(stateName);
        // newState.setHighestAQI(newCounty);
        // newState.setLowestAQI(newCounty);
        // newState.setAvgAQI(1.52);
        newState.setNext(states[key % states.length]);
        states[key % states.length] = newState;
        // hash(key) = key % states.length();
        return newState;
    }
    
    /**
     * Returns true if the counties hash table (within State) needs to be resized (re-hashed) 
     *
     * Resize the hash table when (number of counties)/(array size) >= loadFactor
     * 
     * @return true if resizing needs to happen, false otherwise
     */

     public boolean checkCountiesHTLoadFactor ( State state ) {

	 int loadFactor = state.getLoadFactor();
     int sizeOfTable = state.getCounties().length;
     int numOfCounties = state.getNumberOfCounties();
     if (numOfCounties/sizeOfTable >= loadFactor) {
        return true;
     }
	 return false; 
    }

    /**
     * Resizes (rehashes) the State's counties hashtable by doubling its size.
     * 
     * USE: county.hashCode() as the key into the State's counties hash table.
     */
    public void rehash ( State state ) {

        //look at tomorrow. still not inserting correctly.
        County rehashedTable[] = new County[state.getCounties().length * 2];
        County oldTable[] = state.getCounties();
        //should be going county by county, dk why instructions say state-by-state.
        County ptr = null;
        for (int i = 0; i < state.getCounties().length; i++){
            ptr = oldTable[i];
            while (ptr != null) {
                // County newCounty = new County(ptr.getName(), ptr.getLatitude(), ptr.getLongitude(), rehashedTable[ptr.hashCode() % rehashedTable.length]);
                // rehashedTable[Math.abs(newCounty.getName().hashCode()) % rehashedTable.length] = newCounty;
                // ptr = ptr.getNext();
                County newCounty = new County(ptr.getName(), ptr.getLatitude(), ptr.getLongitude(), rehashedTable[ptr.hashCode() % rehashedTable.length]);
                for (int j = 0; j < ptr.getPollutants().size(); j++){
                    newCounty.getPollutants().add(ptr.getPollutants().get(j));
                }
                rehashedTable[ptr.hashCode() % rehashedTable.length] = newCounty;
                ptr = ptr.getNext();
            }
        }
        state.setCounties(rehashedTable);
    }

    /**
     * This method:
     * 1) Inserts the county (from the input line) into State, if not already present.
     *    Check the State's counties hash table load factor after inserting. The hash table may need
     *    to be resized.
     * 
     * 2) Then inserts the pollutant (from the input line) into County (from the input line), if not already present.
     *    If pollutant is present, update AQI.
     * 
     * Note: no duplicate counties in the State.
     * Note: no duplicate pollutants in the County.
     * 
     * @param inputLine A line from the inputFile with the following format:
     * State Name,County Name,AQI,Latitude,Longitude,Pollutant Name,Color
     * 
     * USE: Math.abs("County Name".hashCode()) as the key into the State's counties hash table.
     * USE: the hash function as: hash(key) = key % array length
     */

    public void addCountyAndPollutant ( State state, String inputLine ) {

        String[] token = inputLine.split(",");
        String countyName = token[1];
        int aqi = Integer.parseInt(token[2]);
        double lat = Double.parseDouble(token[3]);
        double longitude = Double.parseDouble(token[4]);
        String pollutant = token[5];
        String color = token[6];
        County countyList[] = state.getCounties();
        int key = Math.abs(countyName.hashCode());
        int hashkey = key % countyList.length;
        boolean found = false;
        County ptr = null;
        County alreadyFound = null;
        ptr = countyList[hashkey];
            while (ptr != null && !ptr.getName().equals(countyName)){
                ptr = ptr.getNext();
            }
            if (ptr != null && ptr.getName().equals(countyName)){
                found = true;
                alreadyFound = ptr;
            }
        if (!found) {
            County newCounty = new County(countyName, lat, longitude, null);
            state.addCounty(newCounty);
            alreadyFound = newCounty;
            if(checkCountiesHTLoadFactor(state)) {
                ArrayList <Pollutant> listOfPolls = alreadyFound.getPollutants(); //have to do this or for some reason it doesn't add pollutants for counties on the iterations it rehashes.
                boolean found2 = false;
                for (int i = 0; i < listOfPolls.size(); i++){
                    if (listOfPolls.get(i).getName().equals(pollutant)){
                        found2 = true;
                        listOfPolls.get(i).setAQI(aqi);
                        listOfPolls.get(i).setColor(color);
                        break;
                    }
                } if (!found2){
                    Pollutant newPollutant = new Pollutant(pollutant, aqi, color);
                    alreadyFound.getPollutants().add(newPollutant);
                }
                rehash(state);
            }
        }
        ArrayList <Pollutant> listOfPolls = alreadyFound.getPollutants();
        // if (!listOfPolls.contains(newPollutant)){
        //     alreadyFound.getPollutants().add(newPollutant);
        // }
        boolean found2 = false;
        for (int i = 0; i < listOfPolls.size(); i++){
            if (listOfPolls.get(i).getName().equals(pollutant)){
                found2 = true;
                listOfPolls.get(i).setAQI(aqi);
                listOfPolls.get(i).setColor(color);
                break;
            }
        } if (!found2){
            Pollutant newPollutant = new Pollutant(pollutant, aqi, color);
            alreadyFound.getPollutants().add(newPollutant);
        }
    }

    /**
     * Sets states' simple stats AQI for each State in the hash table.
     */

     //fix tomorrow, null ptr exception
    public void setStatesAQIStats() {
    for (int i = 0; i < states.length; i++){
        State ptr = states[i];
        while (ptr != null){
            int min = Integer.MAX_VALUE;
            int max = 0;
            double sum = 0.0;
            int count = 0;
            County[] listOfCounties = ptr.getCounties();
            for (int j = 0; j < listOfCounties.length; j++){
                County ptr2 = listOfCounties[j];
                while (ptr2 != null){
                    ArrayList <Pollutant> pollutantsPerCounty = ptr2.getPollutants();
                    int countyAQI = 0;
                    for (int k = 0; k < pollutantsPerCounty.size(); k++){ //iterates through pollutants
                        countyAQI = pollutantsPerCounty.get(k).getAQI();
                        count++;
                        if (countyAQI > max){
                            max = countyAQI;
                            ptr.setHighestAQI(ptr2);
                        } if (countyAQI < min) {
                            min = countyAQI;
                            ptr.setLowestAQI(ptr2);
                        }
                        sum += countyAQI;
                    }
                    ptr2 = ptr2.getNext();
                }
            }
            ptr.setAvgAQI(sum/count);
            ptr = ptr.getNext();
        }
    }
}



    /**
     * In this method you will find all the counties within a state that have the same parameter name
     * and above the AQI threshold.
     * 
     * @param stateName The name of the state
     * @param pollutantName The parameter name to filter by
     * @param AQITheshold The AQI threshold
     * @return ArrayList<County> List of counties that meet the criteria
     */

    public ArrayList<County> meetsThreshold(String stateName, String pollutantName, int AQITheshold) {
        ArrayList <County> arrayListOfCounties = new ArrayList<>();
        int key = Math.abs((stateName.hashCode()));
        int hashkey = key % states.length;
        State ptr = states[hashkey];
        while (ptr != null && !ptr.getName().equals(stateName)){
            ptr = ptr.getNext();
        }
        if (ptr == null){
            return null;
        } else {
            County[] listOfCounties = ptr.getCounties();
            for (int i = 0; i < listOfCounties.length; i++){
                County ptr2 = listOfCounties[i];
                while (ptr2 != null){
                    ArrayList <Pollutant> listOfPollutants = ptr2.getPollutants();
                    for (int j = 0; j < listOfPollutants.size(); j++){
                        if (listOfPollutants.get(j).getName().equals(pollutantName) && listOfPollutants.get(j).getAQI() >= AQITheshold){
                            arrayListOfCounties.add(ptr2);
                        }
                    }
                    ptr2 = ptr2.getNext();
                }
            }
        }
        return arrayListOfCounties; 
    } 
}
