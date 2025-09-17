package trick;

public class House {
    
    public String house;
    public int weight;

    public House (String house, int weight){ //may not need a next value if using linkedlist implementation directly from java.util.*. 
        this.house = house;
        this.weight = weight;
    }

    public int getWeight (){
        return weight;
    }

    public void setWeight(int weight){
        this.weight = weight;
    }

    public String getName(){
        return house;
    }

    public void setName(String house){
        this.house = house;
    }
    // public void setNext(House next){
    //     this.next = next;
    // }

    // public House getNext(){
    //     return next;
    // }

}
