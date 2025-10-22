/**
 * Toy Object
 * has property of name, brand, price, quantity
 * with a method of setPrice() where you can change
 * the price state of Toy Object.
 */

public class Toy {
        String name;
        String brand;
        double price;
        int quantity;

        void setPrice(double price){
            this.price = price;

        }
    public static void main(String[] args) {
        /*
         * this
         * is a
         * multiline
         * comment
         */

        // create an instance of a Toy class = Toy ojbect
        Toy toy1 = new Toy();
        toy1.name = "Rage pink";
        toy1.brand = "lab vuvu";
        toy1.price = 4500;
        toy1.quantity = 12;
        toy1.setPrice((toy1.price*0.5));

        System.out.println(toy1.price);
    }
}
