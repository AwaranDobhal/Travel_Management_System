package travel.management.system;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database_Connection 
{
	Connection connection;
	Statement statement;
	public Database_Connection()
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/TravelManagementSystem","root", "lionel");
			statement = connection.createStatement();
			//connection.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		new Database_Connection();
	}
}