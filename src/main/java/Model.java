
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Model {
 
	private String username;
	private String usercity;
	private String email;
	private String password;
	private Connection connect=null;
	private PreparedStatement prep=null;
	private int row;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getUsercity() {
		return usercity;
	}
	public void setUsercity(String usercity) {
		this.usercity = usercity;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public int register()  {
		 try {
			connect = JdbcUtil.getDBConnection();
			String sql="INSERT INTO USERS (username,usercity,email,password) VALUES(?,?,?,?)";
			prep=connect.prepareStatement(sql);
			prep.setString(1,username);
			prep.setString(2,usercity);
			prep.setString(3,email);
			prep.setString(4,password);
			
			
			row=prep.executeUpdate();
		 } catch (SQLException e) {
			
			e.printStackTrace();
		 }finally {
			 try {
				JdbcUtil.closeResource(connect, prep);
			 } catch (SQLException e) {
				
				e.printStackTrace();
			 }
		 }
		 
		 return row;
	}
}


