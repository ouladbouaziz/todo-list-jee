package com.todolist.web;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException{
		String nom = req.getParameter("nom");
		
		HttpSession session = req.getSession();
		session.setAttribute("nomUtilisateur", nom);
		
		session.setAttribute("mesTaches", new ArrayList<>());
		session.setAttribute("compteurId", 0);
		
		resp.sendRedirect(req.getContextPath() + "/espace");
	}
}
