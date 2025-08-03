package projectbus;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class booking {
	String passengername;
	int busNo;
	Date date;
	
	booking(){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name of passenger:");
		passengername=sc.next();
		System.out.println("Enter busNo:");
		busNo= sc.nextInt();
		System.out.println("Enter date dd-mm-yyyy");
		String dateInput=sc.next();
		SimpleDateFormat dateFormat=new SimpleDateFormat("dd-mm-yyyy");
		try {
			date=dateFormat.parse(dateInput);
			
		}catch(ParseException e) {
			e.printStackTrace();
		}
		sc.close();
	}
	
	public boolean isAvailable() throws SQLException{
		BusDAO busdao=new BusDAO();
		BookingDAO bookingdao =new BookingDAO();
		int capacity=busdao.getCapacity(busNo);
		int booked= bookingdao.getBookingCount(busNo, date);
		

		return booked<capacity;
		
		
	}}
	
	


