package projectbus;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BusDAO {
	public void displayBusInfo() throws SQLException {
		String query ="Select *from bus";
		Connection con= conn.getConnection();
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(query);
		
		
		while(rs.next()) {
			System.out.println("bus no:"+rs.getInt(1));
			if(rs.getInt(2)==0) 
				System.out.println("ac:no");
			else
				System.out.println("ac:yes");
			System.out.println("capacity:"+rs.getInt(3));
			
		}
		System.out.println("------------------------------");
		
	}
	public int getCapacity(int id) throws SQLException {
		String query="select capacity from bus where id="+id;
		Connection con=conn.getConnection();
		Statement st=con.createStatement();
		ResultSet rs= st.executeQuery(query);
		rs.next();
		return rs.getInt(1);
		
		
	}

}
