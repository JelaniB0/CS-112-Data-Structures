package trick;

public class Candy {

    public String candy;
    public int amount;

    public Candy (String candy, int amount){
        this.candy = candy;
        this.amount = amount;
    }

    public String getCandyName(){
        return candy;
    }

    public void setName(String candy){
        this.candy = candy;
    }

    public int getAmount(){
        return amount;
    }

    public void setAmount(int amount){
        this.amount = amount;
    }

}
