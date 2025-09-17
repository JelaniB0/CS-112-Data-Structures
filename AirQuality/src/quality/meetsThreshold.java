package quality;

import java.text.DecimalFormat;
import java.util.*;

/**
 * This class allows you to test AirQuality objects. 
 * The class:
 * - instantiates an AirQuality object,
 * - calls testAddState and prints
 */
public class meetsThreshold {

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
        ArrayList <County> listofCounties = test.meetsThreshold("Texas", "Carbon monoxide", 120);
        for (int i = 0; i < listofCounties.size(); i++){
            System.out.println(listofCounties.get(i).getName());
        }
    } 

    public static void main(String[] args) {
        testAddState("rehashCounties.csv");
    }
}
