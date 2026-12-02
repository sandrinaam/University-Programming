public class Car extends Vehicle implements IsLandVehicle {
    private int power;

    public Car(double maxSpeed, String model, double price, int power){
        super(maxSpeed, model, price);
        this.power = power;
    }

    public int getPower(){
        return power;
    }

    public void setPower(int power){
        this.power = power;
    }

    @Override
    public double checkPromo(){
        return getPrice() * 0.8;
    }

    public void enterLand(){
        System.out.println("The car moves only in land.");
    }

}
