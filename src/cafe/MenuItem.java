package cafe;

public class MenuItem {
    private String name;
    private int price;

    public MenuItem(String name, int price){
        this.name = name;
        this.price = price;
    }

    public String getName(){
        return name;
    }

    public int getPrice(){
        return price;
    }

    public void serve(){
        System.out.println("How the item is served");
    }

    public class PriceInfo{
        void showPrice(){
            System.out.println(name +" costs " + price);
        }
    }
}
