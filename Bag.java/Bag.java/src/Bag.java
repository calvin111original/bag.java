public class Bag {
    int price = 5000;
    String colour;

    int getPrice() {
        return price;
    }

    static void main(String[] args) {


        Bag myBag = new Bag();

        myBag.colour = "black";
        myBag.price = 5000 ;

        Bag gucci = new Gucci();
        System.out.println("gucci price" + "=" + ( gucci.getPrice()));


        Bag demin = new Demin();
        System.out.println("demin price" + "=" + (demin.getPrice()));

        Bag bag1 = new Bag();
        System.out.println(bag1.getPrice());




        System.out.print("my bag is " + myBag.colour + ",");
        System.out.print("it costs " + myBag.price);
    }
}