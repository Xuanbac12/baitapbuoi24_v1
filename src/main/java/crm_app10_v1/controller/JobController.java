package crm_app10_v1.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm_app10_v1.services.JobServices;
import entity.Job;

@WebServlet(name ="jobController", urlPatterns = {"/job"})
public class JobController extends HttpServlet {
	
	private JobServices jobServices = new JobServices();
  @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	  List<Job> listJob = jobServices.getAll();
	  req.setAttribute("listJob", listJob);
	  req.getRequestDispatcher("groupwork.jsp").forward(req, resp);
}
}
