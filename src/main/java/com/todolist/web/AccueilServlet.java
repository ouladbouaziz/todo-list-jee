package com.todolist.web;
import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/accueil")
public class AccueilServlet extends HttpServlet{
	
	@Override
	public void init() {
		getServletContext().setAttribute("totalTaches", 0);
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException{
		ServletContext ctx = getServletContext();
		Integer totalTaches = (Integer) ctx.getAttribute("totalTaches");
		
		resp.setContentType("text/html;charset=UTF-8");
		PrintWriter out = resp.getWriter();
		
		out.println("<!DOCTYPE html><html><body>");
        out.println("<h1>Todo List App</h1>");
        out.println("<p>Nombre total de tâches créées : <b>" + totalTaches + "</b></p>");
        out.println("<p><a href='login.html'>Se connecter</a></p>");
        out.println("</body></html>");
	}
}
