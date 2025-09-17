package quality;

import java.text.DecimalFormat;
import java.util.*;

/**
 * This class allows you to test AirQuality objects. 
 * The class:
 * - instantiates an AirQuality object,
 * - calls testAddState and prints
 */
public class AddCountyAndPollutant {

    public static AirQuality test;

    // CALL 
    public static void testAddColAndPol(String inputFile) {
        // Creates a new static variable to store AirQuality structure
        // Overwrites any other instances currently present (starts over)
        test = new AirQuality();
        // Calls buildTable on the inputFile in parameters
        test.buildTable(inputFile);
        printEntireTable(test.getHashTable());
    } 
    public static void main(String[] args) {
        testAddColAndPol("rehashCounties.csv");
    }

    public static void printEntireTable(State[] hashtable) {
        StdOut.println();
        int i = 0;
        for (State state : hashtable) {
            if (state == null) StdOut.println("State Index " + i + " " + "EMPTY");
            else StdOut.println("State Index " + i);
            for (State ptr = state; ptr != null; ptr = ptr.getNext()) {
                StdOut.println(ptr.getName() + ":");
                County[] counties = ptr.getCounties();
                int j = 0;
                for (County county : counties) {
                    if (county == null)
                    StdOut.println("  County Index " + j +  ": EMPTY");
                    else
                        StdOut.println("  County Index " + j);
                    for (County ptr2 = county; ptr2 != null; ptr2 = ptr2.getNext()) {
                        StdOut.println( "   -> " + ptr2.getName() + ":");
                        List<Pollutant> pollutants = ptr2.getPollutants();
                        if (pollutants != null && !pollutants.isEmpty()) {
                            for (Pollutant pollutant : pollutants) {
                                StdOut.println("    " + pollutant);
                            }
                        } else {
                            StdOut.println("    No pollutants.");
                        }
                    }
                    j++;

                }
            }
            i++;
        }
    }
}