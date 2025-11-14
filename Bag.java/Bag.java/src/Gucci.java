public class Gucci extends Bag {

    private String logo;
    private String material;
    private double rate =1.85;


    String getLogo(){
        return logo;
    }

    String getMaterial(){
        return material;
   }
    double getRate(){
        return rate;
    }

    int getPrice(){
        return (int) (price * rate);
    }

}


