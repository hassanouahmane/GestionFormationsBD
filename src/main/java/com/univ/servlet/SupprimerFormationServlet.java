package com.univ.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.univ.dao.FormationDAO;

/**
 * Servlet implementation class SupprimerFormationServlet
 */
@WebServlet("/SupprimerFormationServlet")
public class SupprimerFormationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
private FormationDAO formationDAO ;
    
    public void init() {
 	   formationDAO = new FormationDAO();
    }
    
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SupprimerFormationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
       String idparamettre = request.getParameter("id");
        
        if (idparamettre != null && !idparamettre.trim().isEmpty()) {
            try {
                int id = Integer.parseInt(idparamettre);
                
                // Suppression de l'étudiant
                boolean success = formationDAO.supprimer(id);
                
                if (success) {
                    request.setAttribute("message", "Formation supprimé avec succès !");
                } else {
                    request.setAttribute("erreur", "Erreur lors de la suppression de La Formation.");
                }
                
            } catch (NumberFormatException e) {
                request.setAttribute("erreur", "ID invalide !");
            }
        }
        
        response.sendRedirect("ListerFormationServlet");
		
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
