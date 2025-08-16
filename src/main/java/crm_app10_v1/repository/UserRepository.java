package crm_app10_v1.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import config.MySQLConfig;
import entity.User;

public class UserRepository {
	
	/*
	 * Cách đặt tên hàm trong repo để gọi nhớ tới câu truy vấn
	 * 
	 * Ví dụ: SELECT *  find là SELECT, WHERE đại diện chữ By + các điều kiện   
	 *        FROM user u
	 *        WHERE u.email = '' AND u.password = ''
	 *         
	 * vd như: findByEmailAndPassword
	 * 
	 * SELECT *
	 * FROM roles
	 * WHERE name = '' OR id='' => findByNameOrId
	 * 
	 * 2 bảng trở lên thì không có nguyên tắc
	 */
	
   public List<User> findAll(){
	   List<User> listUser = new ArrayList<User>();
	   
	   //Chuẩn bị câu truy vấn
	   String query = "SELECT *\r\n"
	   		+ "FROM users u JOIN roles r ON u.role_id = r.id";
	   
	   //Mở kết nối CSDL
	   Connection connection = MySQLConfig.getConnection();
	   
	   try {
		   //truyền câu query vào csdl vừa mở kết nối
		PreparedStatement statement = connection.prepareStatement(query);
		
		ResultSet resultSet = statement.executeQuery();
		
		while(resultSet.next()) {
			User user = new User();
			user.setFullname(resultSet.getString("fullname"));
			user.setEmail(resultSet.getString("email"));
			user.setId(resultSet.getInt("id"));
			user.setRoleDescription(resultSet.getString("description"));
			
			listUser.add(user);
		}
	} catch (SQLException e) {
		System.out.println("FindAll user " + e.getMessage());
	}
	   
	  return listUser;
   }
}
