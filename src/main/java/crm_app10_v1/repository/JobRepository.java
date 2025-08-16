package crm_app10_v1.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import config.MySQLConfig;
import entity.Job;

public class JobRepository {
    public List<Job> findAll(){
    	List<Job> listJobs = new ArrayList<Job>();
    	DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    	
    	String query = "SELECT *\r\n"
    			+ "FROM jobs j";
    	
    	Connection connection = MySQLConfig.getConnection();
    	
    	try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			ResultSet resultSet = preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				Job job = new Job();
				job.setId(resultSet.getInt("id"));
				job.setName(resultSet.getString("name"));
				
				job.setStartDate(resultSet.getDate("start_date"));
				job.setEndDate(resultSet.getDate("end_date"));


			   
			    listJobs.add(job);
			}
		} catch (SQLException e) {
			System.out.println("Danh sách job " +e.getMessage());
		}
    	return listJobs;
    }
}
