package crm_app10_v1.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm_app10_v1.services.UserServices;
import entity.User;

// /user

@WebServlet(name = "userController" , urlPatterns = {"/user"})
public class UserController extends HttpServlet {
   
	private UserServices userServices = new UserServices();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<User> listUser = userServices.getAllUser();
		
		req.setAttribute("listUser", listUser);
		req.getRequestDispatcher("user-table.jsp").forward(req, resp);
	}
}
