public class SickPatient extends Patient{
    String epikriza;
    String status;
    int dayOfSickness;

    public SickPatient(String name, String address, int egn, String epikriza, String status, int dayOfSickness){
        super(name, address, egn);
        this.epikriza = epikriza;
        this.status = status;
        this.dayOfSickness = dayOfSickness;
    }

    public String getEpikriza(){
        return epikriza;
    }

    public void setEpikriza(){
        this.epikriza = epikriza;
    }

    public String getStatus(){
        return status;
    }

    public void setStatus(){
        this.status = status;
    }

    public int getDayOfSickness(){
        return dayOfSickness;
    }

    public void setDayOfSickness(){
        this.dayOfSickness = dayOfSickness;
    }

    @Override
    public void cure(String medicine, int quantity){
        this.epikriza += "Given medicine: " + medicine + "quantity : " + quantity + "on date: " + this.dayOfSickness;
    }
}
