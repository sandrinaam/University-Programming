public class Hovercraft extends Vehicle implements IsLandVehicle, IsSeaVehicle{
    private int passengers;

    public Hovercraft(double maxSpeed, String model, double price, int passengers){
        super(maxSpeed, model, price);
        this.passengers = passengers;
    }

    public int getPassengers(){
        return passengers;
    }

    public void setPassengers(int passengers){
        this.passengers = passengers;
    }

    @Override
    public double checkPromo(){
        return getPrice() * 0.97;
    }

    public void enterLand(){
        System.out.println("The Hovercraft moves only in land.");
    }

    public void en
            
}
