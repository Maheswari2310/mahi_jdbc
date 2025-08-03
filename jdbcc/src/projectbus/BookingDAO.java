package projectbus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class BookingDAO {
	public int getBookingCount(int busNo, Date date) throws SQLException {
		String query="select count(passenger_name) from booking where bus_no=? and travel_date=?";
		Connection con =conn.getConnection();
		PreparedStatement pst=con.prepareStatement(query);
		
		java.sql.Date sqldate=new java.sql.Date(date.getTime());
		pst.setInt(1, busNo);
		pst.setDate(2, sqldate);
		ResultSet rs=pst.executeQuery();
		rs.next();
		return rs.getInt(1);
		
		
		
	}
	public void addBooking(booking booking) throws SQLException {
		String query="Insert into booking value(?,?,?)";
		Connection con=conn.getConnection();
		java.sql.Date sqldate=new java.sql.Date(booking.date.getTime());
		PreparedStatement pst=con.prepareStatement(query);
		pst.setString(1, booking.passengername);
		pst.setInt(2,booking.busNo);
		pst.setDate(3, sqldate);
		pst.executeUpdate();
	}

}
