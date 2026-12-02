public class Ship extends Vehicle implements IsSeaVehicle{
    private int deadweight;

    public Ship(double maxSpeed, String model, double price, int deadweight){
        super(maxSpeed, model, price);
        this.deadweight = deadweight;
    }

    public int getDeadweight(){
        return deadweight;
    }

    public void setDeadweight(){
        this.deadweight = deadweight;
    }

    @Override
    public double checkPromo(){
        return getPrice() - getPrice() * 0.997;
    }

    public void enterSea(){
        System.out.println("The ship moves only in the sea.");
    }
}
