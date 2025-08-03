package projectbus;

import java.sql.SQLException;
import java.util.Scanner;

public class busbook {

	public static void main(String[] args)  {
		BusDAO busdao=new BusDAO();
		
		try {
			
		
			busdao.displayBusInfo();
			
			int userOpt=1;
			Scanner sc=new Scanner(System.in);
			
			while(userOpt==1) {
				System.out.println("Enter 1 to book and 2 to exit");
				userOpt= sc.nextInt();
				if(userOpt==1) {
					booking Booking=new booking();
					if(Booking.isAvailable()) {
						BookingDAO bookingdao=new BookingDAO();
						bookingdao.addBooking(Booking);
						System.out.println("your booking is confirmed");
						
					}
					else 
						System.out.println("Sorry... Bus is full.. Try another bus or date.");
					
					
				}
			}
			sc.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}
			
			
		
		

	}

}
