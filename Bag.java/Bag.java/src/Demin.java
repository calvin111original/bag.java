public class Demin extends Bag {


    private String pockets;
    private double rate = 2.33;


    String getPockets() {
        return pockets;
    }

    double getRate() {
        return rate;
    }


    int getPrice() {
        return (int) (price * rate);
    }
}
