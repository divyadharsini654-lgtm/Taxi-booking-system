
import java.util.ArrayList;

public class TaxiBookingSystem {
    private ArrayList<Taxi> registeredTaxi=new ArrayList<>();
    public void register(Taxi t){
        registeredTaxi.add(t);
        System.out.println("Taxi Registered Successfully.");
    }
    public void viewTaxi(){
        if(registeredTaxi.isEmpty()){
            System.out.println("No Taxies are Registered.");
        }
        else{
            for(Taxi t:registeredTaxi){
                System.out.println("Taxi Id: "+t.getTaxiId());
                System.out.println("Driver Name: "+t.getDriverName());
                System.out.println("Current Location: "+t.getCurrentLocation());
                System.out.println("Total Earnings: "+t.getTotalEarning());
                System.out.println();
            }
        }
    }
    private ArrayList<String> BookingTaxi=new ArrayList<>();
    public void bookTaxi(int TaxiId,String CustomerName,String PickupLocation,double BookingAmount){
        for(Taxi t:registeredTaxi){
            if(t.getTaxiId()==TaxiId){
                t.setCurrentLocation(PickupLocation);
                t.setTotalEarnings(t.getTotalEarning()+BookingAmount);
                String Booking=TaxiId+" "+CustomerName+" "+PickupLocation+" "+BookingAmount;
                BookingTaxi.add(Booking);
                System.out.println("The Taxi is Booked Successfully.");
                return;
            }
        }
        System.out.println("The Taxi is Not Available.");
    }
    public void BookingHistory(){
        if(!BookingTaxi.isEmpty()){
            for(String Bookingtaxi:BookingTaxi){
                System.out.println(Bookingtaxi);
                return;
            }
        }
        System.out.println("No Taxies are Booked.");
    }
    public void displayTotalEarnings(int TaxiId){
        for(Taxi t:registeredTaxi){
            if(t.getTaxiId()==TaxiId){
                System.out.println("Total Earnings of Taxi(ID:"+TaxiId+"): "+t.getTotalEarning());
                return;
            }
        }
        System.out.println("The Taxi is Not available");
    }
    public void displayTotalNoOfTaxi(){
        System.out.println("Total No of Registered Taxi is: "+registeredTaxi.size());
    }
}
