package election;

/* 
 * Election Analysis class which parses past election data for the house/senate
 * in csv format, and implements methods which can return information about candidates
 * and nationwide election results. 
 * 
 * It stores the election data by year, state, then election using nested linked structures.
 * 
 * The years field is a Singly linked list of YearNodes.
 * 
 * Each YearNode has a states Circularly linked list of StateNodes
 * 
 * Each StateNode has its own singly linked list of ElectionNodes, which are elections
 * that occured in that state, in that year.
 * 
 * This structure allows information about elections to be stored, by year and state.
 * 
 * @author Colin Sullivan
 */
public class ElectionAnalysis {

    // Reference to the front of the Years SLL
    private YearNode years;

    public YearNode years() {
        return years;
    }

    /*
     * Read through the lines in the given elections CSV file
     * 
     * Loop Though lines with StdIn.hasNextLine()
     * 
     * Split each line with:
     * String[] split = StdIn.readLine().split(",");
     * Then access the Year Name with split[4]
     * 
     * For each year you read, search the years Linked List
     * -If it is null, insert a new YearNode with the read year
     * -If you find the target year, skip (since it's already inserted)
     * 
     * If you don't find the read year:
     * -Insert a new YearNode at the end of the years list with the corresponding year.
     * 
     * @param file String filename to parse, in csv format.
     */
    public void readYears(String file) {
      StdIn.setFile(file);
      while(StdIn.hasNextLine()){
        String[] split = StdIn.readLine().split(",");
        int year = Integer.parseInt(split[4]);
        if (years == null){
          YearNode n = new YearNode(year);
          years = n;
        } else {
          YearNode ptr = years;
          while (ptr.getNext() != null && ptr.getYear() != year){
            ptr = ptr.getNext();
          }
          if (ptr.getYear() == year) {
            continue;
          } else {
            YearNode n = new YearNode(year); //this is fine. 
            ptr.setNext(n);
          }
        }
      }
        
    }

    /*
     * Read through the lines in the given elections CSV file
     * 
     * Loop Though lines with StdIn.hasNextLine()
     * 
     * Split each line with:
     * String[] split = StdIn.readLine().split(",");
     * Then access the State Name with split[1] and the year with split[4]
     * 
     * For each line you read, search the years Linked List for the given year.
     * 
     * In that year, search the states list. If the target state exists, continue
     * onto the next csv line. Else, insert a new state node at the END of that year's
     * states list (aka that years "states" reference will now point to that new node).
     * Remember the states list is circularly linked.
     * 
     * @param file String filename to parse, in csv format.
     */
    public void readStates(String file) {
      StdIn.setFile(file);
      while(StdIn.hasNextLine()){
        String[] split = StdIn.readLine().split(",");
        int year = Integer.parseInt(split[4]);
        String state = split[1];
        YearNode selectedYear = years;
        while (selectedYear.getYear() != year){ //got rid of selectedYear.getNext() != null &&. 
          selectedYear = selectedYear.getNext();
        }
        if (selectedYear.getStates() == null) {
          StateNode states = new StateNode(state, null);
          states.setNext(states);
          selectedYear.setStates(states);
        } else {
          StateNode states = selectedYear.getStates();  //end of list
          StateNode ptr = states; 
          do {
            ptr = ptr.getNext();
          } while (!ptr.getStateName().equals(state) && !ptr.equals(states)); //loop here and prevents ptr from moving to another state. 
          if (ptr.getStateName().equals(state)) {
            continue;
          } else {  
            StateNode n = new StateNode (state, null);
            n.setNext(states.getNext());
            states.setNext(n);
            selectedYear.setStates(n); 
          }
        }
      }
        
    }

    /*
     * Read in Elections from a given CSV file, and insert them in the
     * correct states list, inside the correct year node.
     * 
     * Each election has a unique ID, so multiple people (lines) can be inserted
     * into the same ElectionNode in a single year & state.
     * 
     * Before we insert the candidate, we should check that they dont exist already.
     * If they do exist, instead modify their information new data.
     * 
     * The ElectionNode class contains addCandidate() and modifyCandidate() methods for you to use.
     * 
     * @param file String filename of CSV to read from
     */
    public void readElections(String file) {
		  StdIn.setFile(file); //this code seems fine. 
      while(StdIn.hasNextLine()){
        String line = StdIn.readLine();
        String[] split = line.split(",");
        int raceID = Integer.parseInt(split[0]);
        String stateName = split[1];
        int officeID = Integer.parseInt(split[2]);
        boolean senate = split[3].equals("U.S. Senate");
        int year = Integer.parseInt(split[4]);
        String canName = split[5];
        String party = split[6];
        int votes = Integer.parseInt(split[7]);
        boolean winner = split[8].toLowerCase().equals("true");
        YearNode selectedYear = years;
        while (selectedYear.getYear() != year) {
          selectedYear = selectedYear.getNext();
        }
        StateNode selectedState = selectedYear.getStates();
        do {
          if (selectedYear.getStates().getStateName().equals(stateName)){ //look here as well. 
            break;
          }
          selectedState = selectedState.getNext();
        } while(!selectedState.getStateName().equals(stateName)); //got rid of && !selectedState.equals(selectedYear.getStates() -> Code still works
        if (selectedState.getElections() == null) {
          ElectionNode n = new ElectionNode();
          n.setRaceID(raceID);
          n.setSenate(senate);
          n.setoOfficeID(officeID);
          n.addCandidate(canName, votes, party, winner);
          selectedState.setElections(n);
        }else{
          ElectionNode ptr = selectedState.getElections();
          while (ptr.getNext() != null && ptr.getRaceID() != raceID){
            ptr = ptr.getNext();
          }
          if (ptr.getRaceID() == raceID){
            if (ptr.isCandidate(canName)){
              ptr.modifyCandidate(canName, votes, party);
            }else{
              ptr.addCandidate(canName, votes, party, winner);
            }
          } else if (ptr.getNext() == null){
            ElectionNode election = new ElectionNode();
            election.setRaceID(raceID);
            election.setSenate(senate);
            election.setoOfficeID(officeID);
            ptr.setNext(election);
            election.addCandidate(canName, votes, party, winner);
          }
        }
      }        
    }

    /*
     * DO NOT EDIT
     * 
     * Calls the next method to get the difference in voter turnout between two
     * years
     * 
     * @param int firstYear First year to track
     * 
     * @param int secondYear Second year to track
     * 
     * @param String state State name to track elections in
     * 
     * @return int Change in voter turnout between two years in that state
     */
    public int changeInTurnout(int firstYear, int secondYear, String state) {
        // DO NOT EDIT
        int last = totalVotes(firstYear, state);
        int first = totalVotes(secondYear, state);
        return last - first;
    }

    /*
     * Given a state name, find the total number of votes cast
     * in all elections in that state in the given year and return that number
     * 
     * If no elections occured in that state in that year, return 0
     * 
     * Use the ElectionNode method getVotes() to get the total votes for any single
     * election
     * 
     * @param year The year to track votes in
     * 
     * @param stateName The state to track votes for
     * 
     * @return avg number of votes this state in this year
     */
    public int totalVotes(int year, String stateName) {
      int total = 0;
      YearNode selectedYear = years;
      while (selectedYear.getYear() != year && selectedYear.getNext() != null){
        selectedYear = selectedYear.getNext();
      }
      if (selectedYear.getYear() == year){
        total = 0;
      } else {
        return 0;
      }
      StateNode selectedState = selectedYear.getStates();
      StateNode ptr = selectedState;
      do {
        ptr = ptr.getNext();
        }while(!ptr.getStateName().equals(stateName) && !ptr.equals(selectedState));
        if (!ptr.getStateName().equals(stateName)){
          return 0;
        }else{
          ElectionNode stateElections = ptr.getElections();
          for (ElectionNode ptrE = stateElections; ptrE != null; ptrE = ptrE.getNext()){
            total+=ptrE.getVotes();
          }
          return total;
        }
    }

    /*
     * Given a state name and a year, find the average number of votes in that
     * state's elections in the given year
     * 
     * @param year The year to track votes in
     * 
     * @param stateName The state to track votes for
     * 
     * @return avg number of votes this state in this year
     */
    public int averageVotes(int year, String stateName) {
      int count = 0;
      int total = 0;
      YearNode selectedYear = years;
      while (selectedYear.getYear() != year && selectedYear.getNext() != null){
        selectedYear = selectedYear.getNext();
      }
      if (selectedYear.getYear() == year){
        total = 0;
      } else {
        return 0;
      }
      StateNode selectedState = selectedYear.getStates();
      StateNode ptr = selectedState;
      do {
        ptr = ptr.getNext();
        }while(!ptr.getStateName().equals(stateName) && !ptr.equals(selectedState));
        if (!ptr.getStateName().equals(stateName)){
          return 0;
        }else{
          ElectionNode stateElections = ptr.getElections();
          for (ElectionNode ptrE = stateElections; ptrE != null; ptrE = ptrE.getNext()){
            total+=ptrE.getVotes();
            count++;
          }
          return (total/count);
        }
    }

    /*
     * Given a candidate name, return the party they FIRST ran with
     * 
     * Search each year node for elections with the given candidate
     * name. Update that party each time you see the candidates name and
     * return the party they FIRST ran with
     * 
     * @param candidateName name to find
     * 
     * @return String party abbreviation
     */
    public String candidatesParty(String candidateName) {
      String party = null;
      for (YearNode selectedYear = years; selectedYear != null; selectedYear = selectedYear.getNext()){
        StateNode selectedState = selectedYear.getStates();
        StateNode ptr = selectedState;
        do {
          ElectionNode stateElection = ptr.getElections();
          for (ElectionNode ptrE = stateElection; ptrE != null; ptrE = ptrE.getNext()){
            if (!ptrE.getParty(candidateName).equals("No Party Found")){
              party = ptrE.getParty(candidateName);
            }
          }
          ptr = ptr.getNext();
        }while (!ptr.equals(selectedState));
      }
      return party;
  }
}