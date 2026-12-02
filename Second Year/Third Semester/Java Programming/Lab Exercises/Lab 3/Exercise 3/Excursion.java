public class Excursion extends Adventure implements NumberOfNights{
    private int numberHotels;

    public Excursion(String destination, int days, double price, int numberHotels){
        super(destination, days, price);
        this.numberHotels = numberHotels;
    }

    public int getNumberHotels(){
        return numberHotels;
    }

    public void setNumberHotels(int numberHotels){
        this.numberHotels = numberHotels;
    }

    @Override
    public double fixPrice(){
        return getPrice() * 1.1;
    }

    public int calculateNumberOfNights(int days){
        return days - 1;
    }

}
