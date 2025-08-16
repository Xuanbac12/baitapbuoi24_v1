package crm_app10_v1.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import config.MySQLConfig;
import entity.Role;

public class RoleRepository {
	
    public List<Role> findAll(){
    	List<Role> listRoles = new ArrayList<Role>();
    	
    	String query = "SELECT *\r\n"
    			+ "FROM roles r";
    	
    	Connection connection = MySQLConfig.getConnection();
    	
    	try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			ResultSet resultSet = preparedStatement.executeQuery();
			while(resultSet.next()) {
				Role role = new Role();
				role.setId(resultSet.getInt("id"));
				role.setName(resultSet.getString("name"));
				role.setDescription(resultSet.getString("description"));
				
				listRoles.add(role);
			}
		} catch (SQLException e) {
			System.out.println("FindAll role " + e.getMessage());

		}
    	return listRoles;
    }
}
