package com.todolist.web;
import com.todolist.model.Tache;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/espace")
public class EspaceServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException{
		HttpSession session = req.getSession(false);
		String nom = (session != null) ? (String) session.getAttribute("nomUtilisateur") : null;
		
		if(nom == null) {
			resp.sendRedirect(req.getContextPath() + "/login.html");
			return;
		}
		
		List<Tache> mesTaches = (List<Tache>) session.getAttribute("mesTaches");
        
		resp.setContentType("text/html;charset=UTF-8");
		PrintWriter out = resp.getWriter();
		
		out.println("<!DOCTYPE html><html><body>");
        out.println("<h1>Bienvenue " + nom + " !</h1>");
        out.println("<p><a href='logout'>Se deconnecter</a></p>");

        out.println("<h2>Ajouter une tache</h2>");
        out.println("<form method='post' action='ajouterTache'>");
        out.println("<input type='text' name='titre' required>");
        out.println("<button type='submit'>Ajouter</button>");
        out.println("</form>");
        
        out.println("<h2>Mes tâches</h2>");
        if (mesTaches.isEmpty()) {
            out.println("<p>Aucune tache pour l'instant.</p>");
        } else {
            out.println("<table border='1'>");
            out.println("<tr><th>Titre</th><th>Statut</th><th>Action</th></tr>");
            for (Tache t : mesTaches) {
                String statut = t.isTerminee() ? "Terminee" : "En cours";
                String action = t.isTerminee() ? "" :
                    "<a href='terminer?id=" + t.getId() + "'>Marquer terminee</a>";
                out.println("<tr>");
                out.println("<td>" + t.getTitre() + "</td>");
                out.println("<td>" + statut + "</td>");
                out.println("<td>" + action + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");
        }

        out.println("</body></html>");
	}
}
