import java.util.*;
public class Main{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        TaxiBookingSystem tb=new TaxiBookingSystem();
        while(true){
            System.out.println("----------------------------------------------");
            System.out.println("Taxi Booking System...");
            System.out.println("1. Register");
            System.out.println("2. View Registered Taxi");
            System.out.println("3. Book a Taxi");
            System.out.println("4. Display Booking History");
            System.out.println("5. Display Total Earnings in Particular Taxi");
            System.out.println("6. Display all Registered Taxi");
            System.out.println("7. Exit");
            System.out.println("----------------------------------------------");
            int choice=s.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter a Taxi Id:");
                    int TaxiId=s.nextInt();
                    System.out.println("Enter a Driver Name:");
                    String DriverName=s.next();
                    System.out.println("Enter a Current Location:");
                    String CurrentLocation=s.next();
                    tb.register(new Taxi(TaxiId, DriverName, CurrentLocation, 0));
                    break;
                case 2:
                    tb.viewTaxi();
                    break;
                case 3:
                    System.out.println("Enter a Taxi Id:");
                    TaxiId=s.nextInt();
                    System.out.println("Enter Customer Name:");
                    String CustomerName=s.next();
                    System.out.println("Enter a Pickup Location:");
                    String PickupLocation=s.next();
                    System.out.println("Enter a Booking Amount:");
                    double BookingAmount=s.nextDouble();
                    tb.bookTaxi(TaxiId,CustomerName,PickupLocation,BookingAmount);
                    break;
                case 4:
                    tb.BookingHistory();
                    break;
                case 5:
                    System.out.println("Enter a Taxi Id:");
                    TaxiId=s.nextInt();
                    tb.displayTotalEarnings(TaxiId);
                    break;
                case 6:
                    tb.displayTotalNoOfTaxi();
                    break;
                case 7:
                    System.out.println("Thank You...");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}