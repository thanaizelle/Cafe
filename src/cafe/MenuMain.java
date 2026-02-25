package cafe;

public class MenuMain {
    static void main() {
        MenuItem coffee = new Coffee("Espresso", 50);
        MenuItem snack = new Snack("Cake", 100);
        coffee.serve();
        snack.serve();

        MenuItem.PriceInfo price1 = coffee.new PriceInfo();
        MenuItem.PriceInfo price2 = snack.new PriceInfo();
        price1.showPrice();
        price2.showPrice();

        int total = coffee.getPrice() + snack.getPrice();
        System.out.println("Total:" + total);
    }
    }

