package crm_app10_v1.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import config.MySQLConfig;
import entity.User;

@WebServlet(name = "loginController", urlPatterns = {"/login"})
public class LoginController extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.getRequestDispatcher("login.jsp").forward(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		//Chuẩn bị câu truy vấn
		String query = "SELECT *\r\n"
				+ "FROM users u\r\n"
				+ "WHERE u.email = ? AND u.password = ?";
		
		//Mở kết nối CSDL
		Connection connection = MySQLConfig.getConnection();
		
		
		 try {
			//Truyền câu truy vấn vào connection mới vừa kết nối
				
			PreparedStatement preparedStatement= connection.prepareStatement(query);
			//Set tham số cho dấu chấm hỏi bên trong câu query
			preparedStatement.setString(1, email);
			preparedStatement.setString(2, password);
			/*
			 * Hai câu truy vấn thường dùng
			 * excuteQuery : SELECT
			 * excuteUpdate :Không phải là câu SELECT
			 */
			 ResultSet resultSet = preparedStatement.executeQuery();
			 
			 //Tạo một danh sách rỗng để biến dữ liệu từ câu truy vấn trong result set thành mảng/danh sách
			 List<User> listUser = new ArrayList<User>();
			 while(resultSet.next()) {
				 User user = new User();
				 user.setId(resultSet.getInt("id"));
				 user.setFullname(resultSet.getString("fullname"));
				 
				 listUser.add(user);
			 }
			 
			 if(listUser.isEmpty()) {
				 System.out.println("Đăng nhập thất bại");
			 }else {
				 System.out.println("Đăng nhập thành công");
			 }
		} catch (SQLException e) {
			System.out.println("Lỗi thực thi câu truy cấn: " +e.getMessage());
		}
		
		req.getRequestDispatcher("login.jsp").forward(req, resp);
	}
}


