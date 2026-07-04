public class Taxi {
    private int TaxiId;
    private String DriverName;
    private String CurrentLocation;
    private double TotalEarnings;
    public Taxi(int TaxiId,String DriverName,String currentLocation,double TotalEarnings){
        this.TaxiId=TaxiId;
        this.DriverName=DriverName;
        this.CurrentLocation=currentLocation;
        this.TotalEarnings=TotalEarnings;
    }
    public void setTaxiId(int TaxiId){
        this.TaxiId=TaxiId;
    }
    public void setDriverName(String DriverName){
        this.DriverName=DriverName;
    }
    public void setCurrentLocation(String CurrentLocation){
        this.CurrentLocation=CurrentLocation;
    }
    public void setTotalEarnings(double TotalEarnings){
        this.TotalEarnings=TotalEarnings;
    }
    public int getTaxiId(){
        return TaxiId;
    }
    public String getDriverName(){
        return DriverName;
    }
    public String getCurrentLocation(){
        return CurrentLocation;
    }
    public double getTotalEarning(){
        return TotalEarnings;
    }
    public void display(){
        System.out.println("Taxi Id: "+TaxiId);
        System.out.println("Driver Name: "+DriverName);
        System.out.println("Current Location: "+CurrentLocation);
        System.out.println("Total Earning: "+TotalEarnings);
    }
}
