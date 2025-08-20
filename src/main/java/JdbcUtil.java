
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcUtil {

	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		System.out.println("Driver is registered");
	}
	
	public static Connection getDBConnection() throws SQLException{
		String url="jdbc:mysql://localhost:3306/my_info";
		String usernam="root";
		String passsword="8827139159@";
		
		
		return DriverManager.getConnection(url,usernam,passsword);
	}
	public static void closeResource(Connection con,Statement st) throws SQLException{
		
		if(con!=null) {
			con.close();
		}
		if(st!=null) {
			st.close();
		}
	}
}
