package cafe;

public class Snack extends MenuItem{
    public Snack(String name, int price){
        super(name, price);
    }
    public void serve(){
        System.out.println("Serving Snack:" + getName());
    }
}
