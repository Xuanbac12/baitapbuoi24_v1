package crm_app10_v1.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm_app10_v1.services.RoleServices;
import entity.Role;

@WebServlet(name = "roleController", urlPatterns = {"/role"})
public class RoleController extends HttpServlet{
	
	private RoleServices roleServices = new RoleServices();
	
   @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	   List<Role> listRole = roleServices.getAllRole();
	   req.setAttribute("listRole", listRole);
	   
	   req.getRequestDispatcher("role-table.jsp").forward(req, resp);
}
}
