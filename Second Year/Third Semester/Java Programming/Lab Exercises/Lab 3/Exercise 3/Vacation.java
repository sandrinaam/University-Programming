public class Vacation extends Adventure{
    private String nameHotel;

    public Vacation(String destination, int days, double price, String nameHotel){
        super(destination, days, price);
        this.nameHotel = nameHotel;
    }

    public String getNameHotel(){
        return nameHotel;
    }

    public void setNameHotel(String nameHotel){
        this.nameHotel = nameHotel;
    }


    @Override
    public double fixPrice(){
        return getPrice() * 1.4;
    }

}
