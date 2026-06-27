package com.todolist.web;

import com.todolist.model.Tache;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/ajouterTache")
public class AjouterTacheServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws IOException{
		HttpSession session = req.getSession(false);
		if(session == null || session.getAttribute("nomUtilisateur") == null) {
			resp.sendRedirect(req.getContextPath() + "/login.html");
			return;
		}
		
		String titre = req.getParameter("titre");
		
		int compteurId = (Integer) session.getAttribute("compteurId");
		compteurId++;
		session.setAttribute("compteurId", compteurId);
		
		Tache tache = new Tache(compteurId, titre);
		List<Tache> mesTaches = (List<Tache>) session.getAttribute("mesTaches");
		mesTaches.add(tache);
		
		int total = (Integer) getServletContext().getAttribute("totalTaches");
		getServletContext().setAttribute("totalTaches", total + 1);
		
		resp.sendRedirect(req.getContextPath() + "/espace");
	}
}
