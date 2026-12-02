public class Main {
    public static void main(String[] args){
        Car car = new Car(250, "Audi", 5000, 140);
        Hovercraft hovercraft = new Hovercraft(500, "abc", 50000, 600);
        Ship ship = new Ship(1000, "ship", 400000, 5000);


        System.out.println("Car: " + car.getModel() + " Price: " + car.getPrice());
        System.out.println("Promotional price: " + car.checkPromo());

        System.out.println("Hovercaft: " + hovercraft.getModel() + " Price: " + hovercraft.getPrice());
        System.out.println("Promotional price: " + car.checkPromo());

        System.out.println("Ship: " + ship.getModel() + " Price: " + ship.getPrice());
        System.out.println("Promotional price: " + ship.checkPromo());
    }
}
