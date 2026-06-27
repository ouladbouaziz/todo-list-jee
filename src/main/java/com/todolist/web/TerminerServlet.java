package com.todolist.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import com.todolist.model.Tache;
import jakarta.servlet.http.HttpSession;
import java.util.List;


@WebServlet("/terminer")
public class TerminerServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException{
		HttpSession session = req.getSession(false);
		if(session == null || session.getAttribute("nomUtilisateur") == null) {
			resp.sendRedirect(req.getContextPath() + "/login.html");
			return;
		}
		
		int id = Integer.parseInt(req.getParameter("id"));
		
		List<Tache> mesTaches = (List<Tache>) session.getAttribute("mesTaches");
		for(Tache t : mesTaches) {
			if(t.getId() == id) {
				t.setTerminee(true);
				break;
			}
		}
		
		resp.sendRedirect(req.getContextPath() + "/espace");
	}
}
