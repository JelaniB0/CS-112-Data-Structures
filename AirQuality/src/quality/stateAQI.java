package quality;

import java.text.DecimalFormat;
import java.util.*;

/**
 * This class allows you to test AirQuality objects. 
 * The class:
 * - instantiates an AirQuality object,
 * - calls testAddState and prints
 */
public class stateAQI {

    public static AirQuality test;

    // CALL 
    public static void testAddState(String inputFile) {
        // Creates a new static variable to store AirQuality structure
        // Overwrites any other instances currently present (starts over)
        test = new AirQuality();
        // Calls buildTable on the inputFile in parameters
        test.buildTable(inputFile);
        // Calls printStates on the newly created hash table to just print out states
        test.setStatesAQIStats();
        printAQIs(test.getHashTable());


    } 

    public static void main(String[] args) {
        testAddState("pollutedCounties.csv");
    }
    
    /**
     * **DO NOT MODIFY THIS METHOD**
     * Prints the state's avg AQI, and highest and lowest AQI value counties in the state.
     */
    public static void printAQIs(State[] hashtable) {
        for (int i = 0; i < hashtable.length; i++) {
            if (hashtable[i] == null) StdOut.println("EMPTY: State Index " + i);
            else StdOut.println("State Index " + i);
                for (State ptr = hashtable[i]; ptr != null; ptr = ptr.getNext()) {
                DecimalFormat df = new DecimalFormat("0.00");
                StdOut.print(ptr.getName() + ": AvgAQI= " + df.format(ptr.getAvgAQI()) + ", HighestAQI County= " + ptr.getHighestAQI().getName() + ", LowestAQI County= " + ptr.getLowestAQI().getName());
                StdOut.println();
            }
            StdOut.println();
        }
    }
}